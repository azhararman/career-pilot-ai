package com.careerpilot.auth.entity;

import com.careerpilot.auth.enums.AccountStatus;
import com.careerpilot.auth.enums.Role;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "users")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User extends BaseEntity {

    @Column(nullable = false, unique = true, length = 255)
    private String email;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;

    @Enumerated(EnumType.STRING)
    private AccountStatus accountStatus;

    private boolean emailVerified;

    private Instant lastLoginAt;

    /**
     * Private constructor to enforce object creation
     * through the static factory method.
     */
    private User(String email,
                 String password,
                 Role role,
                 AccountStatus accountStatus,
                 boolean emailVerified) {

        this.email = email;
        this.password = password;
        this.role = role;
        this.accountStatus = accountStatus;
        this.emailVerified = emailVerified;
    }

    /**
     * Factory method for new user registration.
     */
    public static User register(String email, String encodedPassword) {

        return new User(
                email,
                encodedPassword,
                Role.USER,
                AccountStatus.PENDING_VERIFICATION,
                false
        );
    }

    /**
     * Marks the user's email as verified.
     */
    public void verifyEmail() {
        this.emailVerified = true;
        this.accountStatus = AccountStatus.ACTIVE;
    }

    /**
     * Updates the user's password.
     */
    public void changePassword(String encodedPassword) {
        this.password = encodedPassword;
    }

    /**
     * Updates the last login timestamp.
     */
    public void updateLastLogin() {
        this.lastLoginAt = Instant.now();
    }

    /**
     * Locks the user account.
     */
    public void lockAccount() {
        this.accountStatus = AccountStatus.LOCKED;
    }

    /**
     * Disables the user account.
     */
    public void disableAccount() {
        this.accountStatus = AccountStatus.DISABLED;
    }
}