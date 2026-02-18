package com.example.quickstartt.auth;

import com.example.quickstartt.security.JwtService;
import com.example.quickstartt.user.AppUser;
import com.example.quickstartt.user.AppUserRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDateTime;
import java.util.UUID;

import static org.springframework.http.HttpStatus.UNAUTHORIZED;


@Service
public class AuthService {
    private final AppUserRepository appUserRepository;
    private final PasswordEncoder encoder; //Şifreyi hashli şekilde tutmak için
    private final JwtService jwtService;
    private final RefreshTokenRepository refreshTokenRepository;


    public AuthService(AppUserRepository appUserRepository,
                       PasswordEncoder encoder,
                       JwtService jwtService,
                       RefreshTokenRepository refreshTokenRepository) {
        this.appUserRepository = appUserRepository;
        this.encoder = encoder;
        this.jwtService = jwtService;
        this.refreshTokenRepository = refreshTokenRepository;
    }

    public AuthResponse register(String email, String password) {
        LocalDateTime now = LocalDateTime.now();

        if (appUserRepository.existsByEmail(email)) {
            throw new RuntimeException("Email already exists");
        }

        AppUser user = new AppUser();
        user.setEmail(email);
        user.setPasswordHash(encoder.encode(password));
        user.setRole("USER");
        appUserRepository.save(user);

        refreshTokenRepository.revokeAllActiveByEmail(user.getEmail(), now);

        String accessToken = jwtService.generateToken(user.getEmail(), user.getRole());
        String refreshToken = UUID.randomUUID().toString();

        RefreshToken rt = new RefreshToken(
                refreshToken,
                user.getEmail(),
                now.plusDays(7)
        );
        refreshTokenRepository.save(rt);
        return new AuthResponse(accessToken,refreshToken);

    }

    @Transactional
    public AuthResponse login(String email, String password) {
        LocalDateTime now = LocalDateTime.now();

        AppUser user = appUserRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!encoder.matches(password, user.getPasswordHash())) {
            throw new RuntimeException(("Invalid credentials"));
        }

        refreshTokenRepository.revokeAllActiveByEmail(user.getEmail(), now);
        String accessToken = jwtService.generateToken(user.getEmail(),user.getRole());
        String refreshToken = UUID.randomUUID().toString();

        RefreshToken rt  = new RefreshToken(
                refreshToken,
                user.getEmail(),
                now.plusDays(7)
        );

        refreshTokenRepository.save(rt);

        return new AuthResponse(accessToken,refreshToken);

    }

    @Transactional
    public AuthResponse refresh(String incomingRefreshToken){
        LocalDateTime now = LocalDateTime.now();

        RefreshToken rt = refreshTokenRepository.findByToken(incomingRefreshToken)
                .orElseThrow(() -> new ResponseStatusException(UNAUTHORIZED,"Invalid refresh token"));

        AppUser user = appUserRepository.findByEmail(rt.getEmail())
                .orElseThrow(() -> new ResponseStatusException(UNAUTHORIZED,"Invalid refresh token"));

        if (rt.getRevokedAt() != null) {
            refreshTokenRepository.revokeAllActiveByEmail(user.getEmail(), now);
            throw new ResponseStatusException(UNAUTHORIZED,"Refresh token reuse detected");
        }

        if (rt.getExpiryDate().isBefore(now)) {
            refreshTokenRepository.revokeAllActiveByEmail(user.getEmail(), now);
            throw new RuntimeException("Refresh token expired");
        }

        String newRefreshToken = UUID.randomUUID().toString();

        rt.setRevokedAt(now);
        rt.setLastUsedAt(now);
        rt.setReplacedByToken(newRefreshToken);
        refreshTokenRepository.save(rt);

        RefreshToken next = new RefreshToken(
                newRefreshToken,
                user.getEmail(),
                now.plusDays(7)
        );
        refreshTokenRepository.save(next);
        String newAccess = jwtService.generateToken(user.getEmail(), user.getRole());

        return new AuthResponse(newAccess, newRefreshToken);
    }
}


