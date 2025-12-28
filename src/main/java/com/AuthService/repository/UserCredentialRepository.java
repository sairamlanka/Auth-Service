package com.AuthService.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.AuthService.entity.UserCredentialEntity;

public interface UserCredentialRepository
        extends JpaRepository<UserCredentialEntity, String> {

    /**
     * Find credential by userId + schoolId
     */
    Optional<UserCredentialEntity> findByUserIdAndSchoolId(
            String userId,
            String schoolId
    );

    /**
     * Check if credentials already exist
     * (used during onboarding)
     */
    boolean existsByUserIdAndSchoolIdAndUserType(
            String userId,
            String schoolId,
            String userType
    );
}
