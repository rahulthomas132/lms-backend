package com.lms.learning_management_system.dto;

public class UserProfileUpdateRequest {

    private String fullName;
    private String email;

    public UserProfileUpdateRequest() {
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}