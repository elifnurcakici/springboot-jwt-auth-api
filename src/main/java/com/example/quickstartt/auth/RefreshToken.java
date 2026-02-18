package com.example.quickstartt.auth;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "refresh_tokens")
public class RefreshToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,unique = true,length = 128)
    private String token;
    @Column(nullable = false)
    private String email;
    @Column(nullable = false)
    private LocalDateTime expiryDate;

    @Column(nullable = false)
    private LocalDateTime createdAt;
    private LocalDateTime lastUsedAt;
    private LocalDateTime revokedAt;
    private String replacedByToken;

    public RefreshToken(){}

    public RefreshToken(String token, String email, LocalDateTime expiryDate){
        this.token = token;
        this.email = email;
        this.expiryDate = expiryDate;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId(){return id;}

    public void setToken(String token){this.token = token;}
    public String getToken(){return token;}

    public void setEmail(String email){this.email = email;}
    public String getEmail(){return email;}

    public void setExpiryDate(LocalDateTime expiryDate){this.expiryDate = expiryDate;}
    public LocalDateTime getExpiryDate(){return expiryDate;}

    public void setCreatedAt(LocalDateTime createdAt){this.createdAt = createdAt;}
    public LocalDateTime getCreatedAt(){return createdAt;}

    public void setLastUsedAt(LocalDateTime lastUsedAt){this.lastUsedAt = lastUsedAt;}
    public LocalDateTime getLastUsedAt(){return lastUsedAt;}

    public void setRevokedAt(LocalDateTime revokedAt){this.revokedAt = revokedAt;}
    public LocalDateTime getRevokedAt(){return revokedAt;}

    public void setReplacedByToken(String replacedByToken){this.replacedByToken = replacedByToken;}
    public String getReplacedByToken(){return replacedByToken;}


    public boolean isExpired(){return expiryDate.isBefore(LocalDateTime.now());}
    public boolean isRevoked(){return revokedAt != null;}

}
