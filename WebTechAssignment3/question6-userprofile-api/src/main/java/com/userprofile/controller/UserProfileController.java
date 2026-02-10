package com.userprofile.controller;

import com.userprofile.model.ApiResponse;
import com.userprofile.model.UserProfile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * REST Controller for User Profile Management
 * All responses wrapped in ApiResponse for consistent response format
 */
@RestController
@RequestMapping("/api/users")
public class UserProfileController {

    // In-memory storage for user profiles
    private List<UserProfile> userProfiles = new ArrayList<>();
    private Long nextId = 1L;

    // Constructor - Initialize with sample data
    public UserProfileController() {
        userProfiles.add(new UserProfile(nextId++, "john_doe", "john@example.com", 
                "John Doe", 28, "USA", "Software developer passionate about coding", true));
        userProfiles.add(new UserProfile(nextId++, "jane_smith", "jane@example.com", 
                "Jane Smith", 32, "UK", "Digital marketing specialist", true));
        userProfiles.add(new UserProfile(nextId++, "mike_wilson", "mike@example.com", 
                "Mike Wilson", 25, "Canada", "Graphic designer and artist", true));
        userProfiles.add(new UserProfile(nextId++, "sarah_jones", "sarah@example.com", 
                "Sarah Jones", 45, "USA", "Business consultant", false));
        userProfiles.add(new UserProfile(nextId++, "david_brown", "david@example.com", 
                "David Brown", 35, "Australia", "Fitness trainer", true));
    }

    /**
     * GET /api/users - Get all user profiles
     * @return ApiResponse with list of all users
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<UserProfile>>> getAllUsers() {
        ApiResponse<List<UserProfile>> response = ApiResponse.success(
                "User profiles retrieved successfully", 
                userProfiles
        );
        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/users/{userId} - Get user by ID
     * @param userId User ID
     * @return ApiResponse with user data or error message
     */
    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserProfile>> getUserById(@PathVariable Long userId) {
        Optional<UserProfile> user = userProfiles.stream()
                .filter(u -> u.getUserId().equals(userId))
                .findFirst();
        
        if (user.isPresent()) {
            ApiResponse<UserProfile> response = ApiResponse.success(
                    "User profile found", 
                    user.get()
            );
            return ResponseEntity.ok(response);
        } else {
            ApiResponse<UserProfile> response = ApiResponse.error(
                    "User profile not found with ID: " + userId
            );
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    /**
     * GET /api/users/search/username/{username} - Search by username
     * @param username Username to search for
     * @return ApiResponse with user data or error message
     */
    @GetMapping("/search/username/{username}")
    public ResponseEntity<ApiResponse<UserProfile>> getUserByUsername(@PathVariable String username) {
        Optional<UserProfile> user = userProfiles.stream()
                .filter(u -> u.getUsername().equalsIgnoreCase(username))
                .findFirst();
        
        if (user.isPresent()) {
            ApiResponse<UserProfile> response = ApiResponse.success(
                    "User found with username: " + username, 
                    user.get()
            );
            return ResponseEntity.ok(response);
        } else {
            ApiResponse<UserProfile> response = ApiResponse.error(
                    "No user found with username: " + username
            );
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    /**
     * GET /api/users/search/country/{country} - Get users by country
     * @param country Country name
     * @return ApiResponse with list of users from the country
     */
    @GetMapping("/search/country/{country}")
    public ResponseEntity<ApiResponse<List<UserProfile>>> getUsersByCountry(@PathVariable String country) {
        List<UserProfile> filteredUsers = userProfiles.stream()
                .filter(u -> u.getCountry().equalsIgnoreCase(country))
                .toList();
        
        ApiResponse<List<UserProfile>> response = ApiResponse.success(
                "Found " + filteredUsers.size() + " user(s) from " + country, 
                filteredUsers
        );
        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/users/search/age-range?min={min}&max={max} - Search by age range
     * @param min Minimum age
     * @param max Maximum age
     * @return ApiResponse with list of users in the age range
     */
    @GetMapping("/search/age-range")
    public ResponseEntity<ApiResponse<List<UserProfile>>> getUsersByAgeRange(
            @RequestParam int min,
            @RequestParam int max) {
        
        List<UserProfile> filteredUsers = userProfiles.stream()
                .filter(u -> u.getAge() >= min && u.getAge() <= max)
                .toList();
        
        ApiResponse<List<UserProfile>> response = ApiResponse.success(
                "Found " + filteredUsers.size() + " user(s) in age range " + min + "-" + max, 
                filteredUsers
        );
        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/users/active - Get all active users
     * @return ApiResponse with list of active users
     */
    @GetMapping("/active")
    public ResponseEntity<ApiResponse<List<UserProfile>>> getActiveUsers() {
        List<UserProfile> activeUsers = userProfiles.stream()
                .filter(UserProfile::isActive)
                .toList();
        
        ApiResponse<List<UserProfile>> response = ApiResponse.success(
                "Found " + activeUsers.size() + " active user(s)", 
                activeUsers
        );
        return ResponseEntity.ok(response);
    }

    /**
     * POST /api/users - Create new user profile
     * @param userProfile User profile object from request body
     * @return ApiResponse with created user
     */
    @PostMapping
    public ResponseEntity<ApiResponse<UserProfile>> createUserProfile(@RequestBody UserProfile userProfile) {
        userProfile.setUserId(nextId++);
        userProfiles.add(userProfile);
        
        ApiResponse<UserProfile> response = ApiResponse.success(
                "User profile created successfully", 
                userProfile
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * PUT /api/users/{userId} - Update user profile
     * @param userId User ID to update
     * @param updatedProfile Updated profile data
     * @return ApiResponse with updated user or error message
     */
    @PutMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserProfile>> updateUserProfile(
            @PathVariable Long userId,
            @RequestBody UserProfile updatedProfile) {
        
        Optional<UserProfile> existingUser = userProfiles.stream()
                .filter(u -> u.getUserId().equals(userId))
                .findFirst();
        
        if (existingUser.isPresent()) {
            UserProfile user = existingUser.get();
            user.setUsername(updatedProfile.getUsername());
            user.setEmail(updatedProfile.getEmail());
            user.setFullName(updatedProfile.getFullName());
            user.setAge(updatedProfile.getAge());
            user.setCountry(updatedProfile.getCountry());
            user.setBio(updatedProfile.getBio());
            user.setActive(updatedProfile.isActive());
            
            ApiResponse<UserProfile> response = ApiResponse.success(
                    "User profile updated successfully", 
                    user
            );
            return ResponseEntity.ok(response);
        } else {
            ApiResponse<UserProfile> response = ApiResponse.error(
                    "Cannot update - User not found with ID: " + userId
            );
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    /**
     * PATCH /api/users/{userId}/activate - Activate user profile
     * @param userId User ID
     * @return ApiResponse with updated user or error message
     */
    @PatchMapping("/{userId}/activate")
    public ResponseEntity<ApiResponse<UserProfile>> activateUser(@PathVariable Long userId) {
        Optional<UserProfile> existingUser = userProfiles.stream()
                .filter(u -> u.getUserId().equals(userId))
                .findFirst();
        
        if (existingUser.isPresent()) {
            UserProfile user = existingUser.get();
            user.setActive(true);
            
            ApiResponse<UserProfile> response = ApiResponse.success(
                    "User profile activated successfully", 
                    user
            );
            return ResponseEntity.ok(response);
        } else {
            ApiResponse<UserProfile> response = ApiResponse.error(
                    "Cannot activate - User not found with ID: " + userId
            );
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    /**
     * PATCH /api/users/{userId}/deactivate - Deactivate user profile
     * @param userId User ID
     * @return ApiResponse with updated user or error message
     */
    @PatchMapping("/{userId}/deactivate")
    public ResponseEntity<ApiResponse<UserProfile>> deactivateUser(@PathVariable Long userId) {
        Optional<UserProfile> existingUser = userProfiles.stream()
                .filter(u -> u.getUserId().equals(userId))
                .findFirst();
        
        if (existingUser.isPresent()) {
            UserProfile user = existingUser.get();
            user.setActive(false);
            
            ApiResponse<UserProfile> response = ApiResponse.success(
                    "User profile deactivated successfully", 
                    user
            );
            return ResponseEntity.ok(response);
        } else {
            ApiResponse<UserProfile> response = ApiResponse.error(
                    "Cannot deactivate - User not found with ID: " + userId
            );
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }

    /**
     * DELETE /api/users/{userId} - Delete user profile
     * @param userId User ID to delete
     * @return ApiResponse with success or error message
     */
    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable Long userId) {
        boolean removed = userProfiles.removeIf(u -> u.getUserId().equals(userId));
        
        if (removed) {
            ApiResponse<Void> response = ApiResponse.success(
                    "User profile deleted successfully", 
                    null
            );
            return ResponseEntity.ok(response);
        } else {
            ApiResponse<Void> response = ApiResponse.error(
                    "Cannot delete - User not found with ID: " + userId
            );
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }
}