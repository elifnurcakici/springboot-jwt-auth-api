package com.example.quickstartt.auth;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
    Optional<RefreshToken> findByToken(String token);
    Optional<RefreshToken> findByEmailAndRevokedAtIsNullOrderByIdDesc(String email);

    @Modifying
    @Transactional
    @Query("""
      update RefreshToken rt
         set rt.revokedAt = :now
       where rt.email = :email
         and rt.revokedAt is null
    """)
    int revokeAllActiveByEmail(@Param("email") String email, @Param("now")LocalDateTime now);

    @Modifying
    @Transactional
    @Query("""
    delete  from RefreshToken rt
    where rt.expiryDate < :now
    """)
    int deleteAllExpired(@Param("now") LocalDateTime now);

}
