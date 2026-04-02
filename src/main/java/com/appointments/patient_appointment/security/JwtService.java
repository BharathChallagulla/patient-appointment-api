package com.appointments.patient_appointment.security;

import com.appointments.patient_appointment.model.UserAccount;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {

    @Value("${app.jwt.secret}")
    private String secret;

    @Value("${app.jwt.expiration}")
    private long expiration;

    // Generates a JWT token from a UserDetails object
    public String generateToken(UserDetails userDetails) {
        UserAccount account = (UserAccount) userDetails;
        return Jwts.builder()
                .subject(userDetails.getUsername())        // who the token is for
                .claim("role", account.getRole())          // custom data we embed
                .issuedAt(new Date())                      // when it was created
                .expiration(new Date(System.currentTimeMillis() + expiration)) // when it dies
                .signWith(getSigningKey())                 // sign it with our secret
                .compact();                                // build the string
    }

    // Pulls the username out of a token
    public String extractUsername(String token) {
        return extractClaims(token).getSubject();
    }

    // Checks token is valid — username matches and not expired
    public boolean isTokenValid(String token, UserDetails userDetails) {
        String username = extractUsername(token);
        return username.equals(userDetails.getUsername()) && !isTokenExpired(token);
    }

    // Checks if the expiry date is in the past
    private boolean isTokenExpired(String token) {
        return extractClaims(token).getExpiration().before(new Date());
    }

    // Parses the token and returns all claims inside it
    private Claims extractClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    // Converts the base64 secret string into a real cryptographic key
    private SecretKey getSigningKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secret);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}