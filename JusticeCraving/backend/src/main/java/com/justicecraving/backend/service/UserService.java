package com.justicecraving.backend.service;

import com.justicecraving.backend.exception.BadRequestException;
import com.justicecraving.backend.exception.ResourceNotFoundException;
import com.justicecraving.backend.model.User;
import com.justicecraving.backend.repository.UserRepository;
import com.justicecraving.backend.security.UserDetailsImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * User Service
 * Manages user profiles and accounts
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    /**
     * Get current user profile
     */
    public User getCurrentUserProfile() {
        return getCurrentUser();
    }

    /**
     * Update user profile
     */
    @Transactional
    public User updateProfile(String fullName, String phoneNumber, String address) {
        log.info("Updating user profile");

        User user = getCurrentUser();

        if (fullName != null)
            user.setFullName(fullName);
        if (phoneNumber != null)
            user.setPhoneNumber(phoneNumber);
        if (address != null)
            user.setAddress(address);

        return userRepository.save(user);
    }

    /**
     * Change password
     */
    @Transactional
    public void changePassword(String currentPassword, String newPassword) {
        log.info("Changing password for user");

        User user = getCurrentUser();

        if (!passwordEncoder.matches(currentPassword, user.getPassword())) {
            throw new BadRequestException("Current password is incorrect");
        }

        if (newPassword.length() < 6) {
            throw new BadRequestException("New password must be at least 6 characters");
        }

        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);

        log.info("Password changed successfully");
    }

    /**
     * Get user by ID (admin)
     */
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
    }

    /**
     * Get all users (admin)
     */
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    /**
     * Deactivate user account
     */
    @Transactional
    public void deactivateAccount() {
        log.info("Deactivating user account");

        User user = getCurrentUser();
        user.setIsActive(false);
        userRepository.save(user);

        log.info("Account deactivated successfully");
    }

    /**
     * Toggle user active status (admin)
     */
    @Transactional
    public User toggleUserStatus(Long userId) {
        log.info("Toggling user status for: {}", userId);

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        user.setIsActive(!user.getIsActive());
        return userRepository.save(user);
    }

    /**
     * Get current authenticated user
     */
    private User getCurrentUser() {
        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();

        return userRepository.findById(userDetails.getId())
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userDetails.getId()));
    }
}
