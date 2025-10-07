package com.auth.service;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class JwtService {

    private final Key signingKey;
    private final long accessTokenValiditySec;
    private final long refreshTokenValiditySec;

    public JwtService(
            @Value("${app.jwt.secret}") String secret,
            @Value("${app.jwt.access-token-expiration-sec}") long accessTokenValiditySec,
            @Value("${app.jwt.refresh-token-expiration-sec}") long refreshTokenValiditySec
    ){
        // convert secret to key (HMAC SHA-256)
        this.signingKey = Keys.hmacShaKeyFor(secret.getBytes());
        this.accessTokenValiditySec = accessTokenValiditySec;
        this.refreshTokenValiditySec = refreshTokenValiditySec;
    }

    public String generateAccessToken(String username, Set<String> roles){
        Instant now = Instant.now();
        return Jwts.builder()
                .setSubject(username)
                .claim("roles", roles)
                .setIssuedAt(Date.from(now))
                .setExpiration(Date.from(now.plusSeconds(accessTokenValiditySec)))
                .signWith(signingKey, SignatureAlgorithm.HS256)
                .compact();
    }

    public String generateRefreshToken(){
        // refresh token can be a random UUID string (we store it server-side)
        return UUID.randomUUID().toString();
    }

    public boolean validateAccessToken(String token){
        try {
            Jwts.parserBuilder().setSigningKey(signingKey).build().parseClaimsJws(token);
            return true;
        } catch (JwtException ex) {
            return false;
        }
    }

    public String getUsernameFromAccessToken(String token){
        Claims claims = Jwts.parserBuilder().setSigningKey(signingKey).build().parseClaimsJws(token).getBody();
        return claims.getSubject();
    }

    @SuppressWarnings("unchecked")
    public Set<String> getRolesFromAccessToken(String token){
        Claims claims = Jwts.parserBuilder().setSigningKey(signingKey).build().parseClaimsJws(token).getBody();
        Object roles = claims.get("roles");
        if (roles instanceof Collection<?> col) {
            return col.stream().map(Object::toString).collect(Collectors.toSet());
        }
        return Collections.emptySet();
    }

    public long getRefreshTokenValiditySec(){
        return refreshTokenValiditySec;
    }
}
