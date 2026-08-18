package com.lms.learning_management_system.Controller;

import com.lms.learning_management_system.Entity.User;
import com.lms.learning_management_system.Repository.UserRepository;
import com.lms.learning_management_system.Service.UserService;
import com.lms.learning_management_system.dto.UserProfileResponse;
import com.lms.learning_management_system.dto.UserProfileUpdateRequest;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;
    private final UserRepository userRepository;

    public UserController(
            UserService service,
            UserRepository userRepository) {

        this.service = service;
        this.userRepository = userRepository;
    }

    // Logged-in user's profile
    @GetMapping("/me")
    public UserProfileResponse getMyProfile(
            Authentication authentication) {

        User currentUser =
                getCurrentUser(authentication);

        return convertToProfileResponse(currentUser);
    }

    // Update logged-in user's profile
    @PutMapping("/me")
    public UserProfileResponse updateMyProfile(
            @RequestBody UserProfileUpdateRequest request,
            Authentication authentication) {

        User currentUser =
                getCurrentUser(authentication);

        String fullName = request.getFullName() == null
                ? ""
                : request.getFullName().trim();

        String email = request.getEmail() == null
                ? ""
                : request.getEmail().trim();

        if (fullName.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Full name is required"
            );
        }

        if (email.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Email address is required"
            );
        }

        boolean emailBelongsToAnotherUser =
                userRepository.findByEmail(email)
                        .filter(existingUser ->
                                !existingUser.getId()
                                        .equals(currentUser.getId())
                        )
                        .isPresent();

        if (emailBelongsToAnotherUser) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Email address is already registered"
            );
        }

        currentUser.setFullName(fullName);
        currentUser.setEmail(email);

        User updatedUser =
                userRepository.save(currentUser);

        return convertToProfileResponse(updatedUser);
    }

    // Admin CRUD endpoints
    @PostMapping
    public User createUser(@RequestBody User user) {
        return service.createUser(user);
    }

    @GetMapping
    public List<User> getAllUsers() {
        return service.getAllUsers();
    }

    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return service.getUserById(id);
    }

    @PutMapping("/{id}")
    public User updateUser(
            @PathVariable Long id,
            @RequestBody User user) {

        return service.updateUser(id, user);
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {

        service.deleteUser(id);

        return "User Deleted Successfully";
    }

    private User getCurrentUser(
            Authentication authentication) {

        if (authentication == null ||
                !authentication.isAuthenticated()) {

            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Authentication is required"
            );
        }

        return userRepository
                .findByUsername(authentication.getName())
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Logged-in user was not found"
                        )
                );
    }

    private UserProfileResponse convertToProfileResponse(
            User user) {

        String roleName = user.getRole() == null
                ? "USER"
                : user.getRole().getRoleName();

        return new UserProfileResponse(
                user.getId(),
                user.getUsername(),
                user.getFullName(),
                user.getEmail(),
                roleName
        );
    }
}