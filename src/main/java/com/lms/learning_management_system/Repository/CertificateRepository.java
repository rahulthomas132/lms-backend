package com.lms.learning_management_system.Repository;

import com.lms.learning_management_system.Entity.Certificate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CertificateRepository
        extends JpaRepository<Certificate, Long> {

    List<Certificate> findByUserId(Long userId);

    Optional<Certificate> findByUser_IdAndCourseName(
            Long userId,
            String courseName
    );
}