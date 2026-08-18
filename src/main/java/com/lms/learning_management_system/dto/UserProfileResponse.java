package com.lms.learning_management_system.dto;

public class UserProfileResponse {

    private Long id;
    private String username;
    private String fullName;
    private String email;
    private String role;

    public UserProfileResponse(
            Long id,
            String username,
            String fullName,
            String email,
            String role) {

        this.id = id;
        this.username = username;
        this.fullName = fullName;
        this.email = email;
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }
}