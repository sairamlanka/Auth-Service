package com.AuthService.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
    name = "user_credentials",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = {"user_id"})
    }
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserCredentialEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Reference to domain user (Teacher ID)
     */
    @Column(name = "user_id", unique = true , nullable = false)
    private String userId;

    /**
     * TEACHER / STUDENT / ADMIN
     */
    @Column(name = "user_type", nullable = false, length = 30)
    private String userType;

    /**
     * School context
     */
    @Column(name = "school_id", nullable = false, length = 50)
    private String schoolId;
    
    @Column(name = "email", unique = true, length = 50)
    private String email;

    /**
     * BCrypt / Argon2 hash only
     */
    @Column(name = "password_hash", nullable = false, length = 255)
    private String passwordHash;

    /**
     * Forces reset on first login
     */
    @Column(name = "password_expired", nullable = false)
    private boolean passwordExpired = true;

    /**
     * created_at + 3 months
     */
    @Column(name = "password_expiry_date", nullable = false)
    private LocalDate passwordExpiryDate;

    /**
     * ACTIVE / LOCKED / DISABLED
     */
    @Column(name = "account_status", nullable = false, length = 30)
    private String accountStatus;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    /* ============================
       JPA Lifecycle Hooks
       ============================ */

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = this.createdAt;

        if (this.passwordExpiryDate == null) {
            this.passwordExpiryDate = LocalDate.now().plusMonths(3);
        }
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
