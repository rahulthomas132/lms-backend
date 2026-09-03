package com.lms.learning_management_system.Service;

import com.lms.learning_management_system.Entity.Certificate;

import java.util.List;

public interface CertificateService {

    Certificate generateCertificate(Long userId, Long courseId);

    List<Certificate> getCertificatesByUser(Long userId);

    // Admin - view every issued certificate
    List<Certificate> getAllCertificates();

    Certificate getCertificateById(Long id);

    void deleteCertificate(Long id);
}