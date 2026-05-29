package com.ecommerce.ProductManagement.service;

import com.ecommerce.ProductManagement.models.Users;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
@Data
public class JwtService {

    @Value("${spring.application.jwt.secret.key}")
    private String key;

    @Value("${spring.application.jwt.secret.expiry}")
    private Long expiration;

    private SecretKey getsecretKey(){
        return Keys.hmacShaKeyFor(Decoders.BASE64URL.decode(key));
    }

    public String generateToken(Users user){
        return Jwts.builder()
                .subject(user.getUsername())
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(getsecretKey())
                .compact();
    }

    public Claims extractAllClaims(String token){
        return Jwts.parser().verifyWith(getsecretKey()).build().parseSignedClaims(token).getPayload();
    }
    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    public boolean isTokenExpired(String token) {
        return extractAllClaims(token)
                .getExpiration()
                .before(new Date());
    }

    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }
}
