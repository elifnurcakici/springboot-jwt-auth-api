package com.example.quickstartt.security;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Service
public class JwtService {
    private final Key key;
    private final long ttlMillis;

    public JwtService(
            @Value("${app.jwt.secret:01234567890123456789012345678901}")String secret,
            @Value("${app.jwt.ttlSeconds:3600}") long ttlSeconds
    ){
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.ttlMillis = ttlSeconds * 1000L;
    }

    public String generateToken(String email, String role){
        Date now = new Date();
        Date exp = new Date(now.getTime() + ttlMillis);

        return Jwts.builder()
                .setSubject(email)
                .claim("role",role)
                .setIssuedAt(now)
                .setExpiration(exp)
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public Claims parse(String token){
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public String extractEmail(String token){
        return parse(token).getSubject();
    }

    public boolean isTokenValid(String token){
        try{
            parse(token);
            return true;
        }catch(Exception e){
            return false;
        }
    }
}
