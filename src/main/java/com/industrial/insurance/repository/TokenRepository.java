package com.industrial.insurance.repository;

import com.industrial.insurance.entity.PasswordResetToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface TokenRepository extends JpaRepository<PasswordResetToken, Long> {

    // Used later when the user clicks the link
    Optional<PasswordResetToken> findByToken(String token);

    // Optional: Clean up old tokens for the same email
    void deleteByEmail(String email);
}