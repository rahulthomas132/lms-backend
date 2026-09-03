package com.lms.learning_management_system.Controller;

import com.lms.learning_management_system.Entity.Certificate;
import com.lms.learning_management_system.Entity.User;
import com.lms.learning_management_system.Repository.UserRepository;
import com.lms.learning_management_system.Service.CertificateService;
import com.lms.learning_management_system.dto.CertificateResponse;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

@RestController
@RequestMapping("/api/certificates")
public class CertificateController {

    private final CertificateService certificateService;
    private final UserRepository userRepository;

    public CertificateController(
            CertificateService certificateService,
            UserRepository userRepository) {

        this.certificateService = certificateService;
        this.userRepository = userRepository;
    }

    // Admin generates a certificate
    @PostMapping("/{userId}/{courseId}")
    public CertificateResponse generateCertificate(

            @PathVariable Long userId,
            @PathVariable Long courseId) {

        Certificate certificate =
                certificateService.generateCertificate(
                        userId,
                        courseId
                );

        return convertToResponse(certificate);

    }
    // Admin views all issued certificates
    @GetMapping
    public List<CertificateResponse> getAllCertificates() {

        return certificateService
                .getAllCertificates()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Logged-in student gets only their certificates
    @GetMapping("/me")
    public List<CertificateResponse> getMyCertificates(
            Authentication authentication) {

        User currentUser = getCurrentUser(authentication);

        return certificateService
                .getCertificatesByUser(currentUser.getId())
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public CertificateResponse getCertificateById(
            @PathVariable Long id,
            Authentication authentication) {

        Certificate certificate =
                getAuthorizedCertificate(id, authentication);

        return convertToResponse(certificate);
    }

    @GetMapping("/{id}/download")
    public ResponseEntity<Resource> downloadCertificate(
            @PathVariable Long id,
            Authentication authentication) {

        Certificate certificate =
                getAuthorizedCertificate(id, authentication);

        if (certificate.getPdfPath() == null ||
                certificate.getPdfPath().isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Certificate PDF is not available"
            );
        }

        Path pdfPath = Path.of(certificate.getPdfPath())
                .toAbsolutePath()
                .normalize();

        if (!Files.exists(pdfPath) ||
                !Files.isReadable(pdfPath)) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Certificate PDF file was not found"
            );
        }

        Resource resource =
                new FileSystemResource(pdfPath);

        String fileName = pdfPath.getFileName().toString()
                .replace("\"", "");

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" +
                                fileName + "\""
                )
                .body(resource);
    }

    // Admin deletes a certificate
    @DeleteMapping("/{id}")
    public String deleteCertificate(
            @PathVariable Long id) {

        certificateService.deleteCertificate(id);

        return "Certificate deleted successfully";
    }

    private User getCurrentUser(
            Authentication authentication) {

        return userRepository
                .findByUsername(authentication.getName())
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Logged-in user was not found"
                        )
                );
    }

    private Certificate getAuthorizedCertificate(
            Long certificateId,
            Authentication authentication) {

        Certificate certificate =
                certificateService.getCertificateById(
                        certificateId
                );

        User currentUser = getCurrentUser(authentication);

        boolean isAdmin = authentication
                .getAuthorities()
                .stream()
                .anyMatch(authority ->
                        authority.getAuthority()
                                .equals("ROLE_ADMIN")
                );

        boolean isOwner =
                certificate.getUser() != null &&
                        certificate.getUser()
                                .getId()
                                .equals(currentUser.getId());

        if (!isAdmin && !isOwner) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You cannot access this certificate"
            );
        }

        return certificate;
    }

    // =====================================================
// STUDENT - GENERATE OWN CERTIFICATE
// =====================================================

    @PostMapping("/me/courses/{courseId}/generate")
    public CertificateResponse generateMyCertificate(
            @PathVariable Long courseId,
            Authentication authentication) {

        User currentUser =
                getCurrentUser(authentication);

        Certificate certificate =
                certificateService
                        .generateCertificate(
                                currentUser.getId(),
                                courseId
                        );

        return convertToResponse(
                certificate
        );
    }

    private CertificateResponse convertToResponse(
            Certificate certificate) {

        return new CertificateResponse(
                certificate.getId(),
                certificate.getStudentName(),
                certificate.getCourseName(),
                certificate.getCertificateNumber(),
                certificate.getIssueDate()
        );
    }
}