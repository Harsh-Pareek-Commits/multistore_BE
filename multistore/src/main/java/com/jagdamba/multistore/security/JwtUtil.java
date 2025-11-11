package com.jagdamba.multistore.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Component
public class JwtUtil {

    @Value("${app.jwt.secret}")
    private String secret; // Base64 encoded 32-byte (256-bit) key recommended

    @Value("${app.jwt.expiration-ms:86400000}")
    private long expirationMs;

    private SecretKey key;

    @PostConstruct
    public void init() {
        if (secret == null || secret.isBlank()) {
            throw new IllegalStateException("app.jwt.secret is not configured");
        }
        // decode Base64 -> use Keys.hmacShaKeyFor to create SecretKey
        byte[] keyBytes = Decoders.BASE64.decode(secret.trim());
        this.key = Keys.hmacShaKeyFor(keyBytes); // will throw WeakKeyException if too short
    }

    /**
     * General method: generate token with subject and arbitrary extra claims map.
     */
    public String generateToken(String subject, Map<String, Object> extraClaims) {
        long now = System.currentTimeMillis();
        JwtBuilder builder = Jwts.builder()
                .setSubject(subject)
                .setIssuedAt(new Date(now))
                .setExpiration(new Date(now + expirationMs))
                .signWith(key, SignatureAlgorithm.HS256);

        if (extraClaims != null && !extraClaims.isEmpty()) {
            builder.addClaims(extraClaims);
        }
        return builder.compact();
    }

    /**
     * Convenience overload used by AuthServiceImpl:
     * generateToken(username, userId, storeId, role)
     */
    public String generateToken(String subject, Long userId, Long storeId, String role) {
        Map<String, Object> claims = new HashMap<>();
        if (Objects.nonNull(userId)) claims.put("userId", userId);
        if (Objects.nonNull(storeId)) claims.put("storeId", storeId);
        if (role != null && !role.isBlank()) claims.put("role", role);
        return generateToken(subject, claims);
    }

    /**
     * Validate token and return parsed Jws<Claims>.
     * Throws JwtException on invalid token.
     */
    public Jws<Claims> validate(String token) throws JwtException {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token);
    }

    /**
     * Convenience - get subject (username) from a token (will validate).
     */
    public String getSubject(String token) {
        return validate(token).getBody().getSubject();
    }

    /**
     * Check token expiration (true if expired)
     */
    public boolean isExpired(String token) {
        try {
            Date exp = validate(token).getBody().getExpiration();
            return exp.before(new Date());
        } catch (JwtException e) {
            // treat invalid tokens as "expired" for callers that just want a boolean
            return true;
        }
    }
}