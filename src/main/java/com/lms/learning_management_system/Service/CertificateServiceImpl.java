package com.lms.learning_management_system.Service;

import com.lms.learning_management_system.Entity.Certificate;
import com.lms.learning_management_system.Entity.Course;
import com.lms.learning_management_system.Entity.Enrollment;
import com.lms.learning_management_system.Entity.User;
import com.lms.learning_management_system.Repository.CertificateRepository;
import com.lms.learning_management_system.Repository.CourseRepository;
import com.lms.learning_management_system.Repository.EnrollmentRepository;
import com.lms.learning_management_system.Repository.UserRepository;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.awt.Color;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class CertificateServiceImpl implements CertificateService {

    private final CertificateRepository certificateRepository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;

    public CertificateServiceImpl(
            CertificateRepository certificateRepository,
            UserRepository userRepository,
            CourseRepository courseRepository,
            EnrollmentRepository enrollmentRepository) {

        this.certificateRepository = certificateRepository;
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    @Override
    public Certificate generateCertificate(
            Long userId,
            Long courseId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found.")
                );

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new RuntimeException("Course not found.")
                );

        Enrollment enrollment = enrollmentRepository
                .findFirstByStudent_IdAndCourse_IdOrderByIdDesc(
                        userId,
                        courseId
                )
                .orElseThrow(() ->
                        new RuntimeException(
                                "Student is not enrolled in this course."
                        )
                );

        if (enrollment.getProgressPercentage() < 100) {
            throw new RuntimeException(
                    "Certificate can be generated only after completing the course."
            );
        }

        Certificate certificate = certificateRepository
                .findByUser_IdAndCourseName(
                        userId,
                        course.getCourseName()
                )
                .orElseGet(Certificate::new);

        certificate.setUser(user);
        certificate.setStudentName(user.getFullName());
        certificate.setCourseName(course.getCourseName());

        if (certificate.getCertificateNumber() == null
                || certificate.getCertificateNumber().isBlank()) {

            certificate.setCertificateNumber(
                    "CERT-" + UUID.randomUUID()
            );
        }

        if (certificate.getIssueDate() == null
                || certificate.getIssueDate().isBlank()) {

            certificate.setIssueDate(LocalDate.now().toString());
        }

        certificate.setPdfPath(
                createCertificatePdf(certificate)
        );

        return certificateRepository.save(certificate);
    }

    @Override
    public List<Certificate> getCertificatesByUser(Long userId) {
        return certificateRepository.findByUserId(userId);
    }
    @Override
    public List<Certificate> getAllCertificates() {
        return certificateRepository.findAll();
    }

    @Override
    public Certificate getCertificateById(Long id) {
        return certificateRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Certificate not found.")
                );
    }

    @Override
    public void deleteCertificate(Long id) {
        certificateRepository.deleteById(id);
    }

    private String createCertificatePdf(
            Certificate certificate) {

        try {
            Path certificateFolder = Paths
                    .get("generated-certificates")
                    .toAbsolutePath()
                    .normalize();

            Files.createDirectories(certificateFolder);

            String safeCertificateNumber =
                    certificate.getCertificateNumber()
                            .replaceAll("[^a-zA-Z0-9-]", "");

            Path pdfPath = certificateFolder.resolve(
                    safeCertificateNumber + ".pdf"
            );

            try (OutputStream outputStream =
                         Files.newOutputStream(pdfPath)) {

                Document document = new Document(
                        PageSize.A4.rotate(),
                        55,
                        55,
                        55,
                        55
                );

                PdfWriter.getInstance(document, outputStream);

                document.open();

                Font titleFont = new Font(
                        Font.HELVETICA,
                        32,
                        Font.BOLD,
                        new Color(79, 70, 229)
                );

                Font nameFont = new Font(
                        Font.HELVETICA,
                        25,
                        Font.BOLD,
                        new Color(15, 23, 42)
                );

                Font courseFont = new Font(
                        Font.HELVETICA,
                        20,
                        Font.BOLD,
                        new Color(67, 56, 202)
                );

                Font textFont = new Font(
                        Font.HELVETICA,
                        14,
                        Font.NORMAL,
                        new Color(71, 85, 105)
                );

                Paragraph title =
                        new Paragraph(
                                "Certificate of Completion",
                                titleFont
                        );

                title.setAlignment(Element.ALIGN_CENTER);
                title.setSpacingAfter(35);
                document.add(title);

                Paragraph awardedText =
                        new Paragraph(
                                "This certificate is proudly awarded to",
                                textFont
                        );

                awardedText.setAlignment(Element.ALIGN_CENTER);
                awardedText.setSpacingAfter(16);
                document.add(awardedText);

                Paragraph studentName =
                        new Paragraph(
                                certificate.getStudentName(),
                                nameFont
                        );

                studentName.setAlignment(Element.ALIGN_CENTER);
                studentName.setSpacingAfter(25);
                document.add(studentName);

                Paragraph completionText =
                        new Paragraph(
                                "for successfully completing the course",
                                textFont
                        );

                completionText.setAlignment(Element.ALIGN_CENTER);
                completionText.setSpacingAfter(12);
                document.add(completionText);

                Paragraph courseName =
                        new Paragraph(
                                certificate.getCourseName(),
                                courseFont
                        );

                courseName.setAlignment(Element.ALIGN_CENTER);
                courseName.setSpacingAfter(38);
                document.add(courseName);

                Paragraph details =
                        new Paragraph(
                                "Certificate ID: "
                                        + certificate.getCertificateNumber()
                                        + "\nIssued on: "
                                        + certificate.getIssueDate(),
                                textFont
                        );

                details.setAlignment(Element.ALIGN_CENTER);
                document.add(details);

                document.close();
            }

            return pdfPath.toString();

        } catch (Exception exception) {
            throw new RuntimeException(
                    "Unable to generate certificate PDF.",
                    exception
            );
        }
    }
}