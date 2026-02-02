package com.saas.main.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.List;

@Service
public class JwtService {

    // Must match the key in API Gateway
    private static final String SECRET_KEY = "YourSuperSecretKeyForJwtSigningThatMustBeVeryLongToEnsureSecurityAndIntegrityOfTheTokenGenerationProcess";
    private static final long EXPIRATION_TIME = 86400000; // 1 day

    private SecretKey getSignInKey() {
        byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String generateToken(String email, String role, List<String> tenants, String currentTenant) {
        return Jwts.builder()
                .subject(email)
                .claim("role", role)
                .claim("tenants", tenants)
                .claim("current_tenant", currentTenant)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(getSignInKey())
                .compact();
    }

    public void validateToken(String token) {
        Jwts.parser().verifyWith(getSignInKey()).build().parseSignedClaims(token);
    }

    public Claims getClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSignInKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
