package com.lms.learning_management_system;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordHashGenerator {

    public static void main(String[] args) {

        String newPassword = "Password@123";

        String encryptedPassword =
                new BCryptPasswordEncoder()
                        .encode(newPassword);

        System.out.println(encryptedPassword);
    }
}