package com.lms.learning_management_system.Repository;

import com.lms.learning_management_system.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // =========================
    // LOGIN / USER LOOKUP
    // =========================

    Optional<User> findByUsername(String username);

    Optional<User> findByEmail(String email);


    // =========================
    // VALIDATION
    // =========================

    boolean existsByEmail(String email);

    boolean existsByUsername(String username);


    // =========================
    // ADMIN - ROLE COUNTS
    // =========================

    long countByRole_RoleName(String roleName);


    // =========================
    // ADMIN - USERS BY ROLE
    // =========================

    List<User> findByRole_RoleName(String roleName);
}