package pk.kj.pasir_kantor_jolanta.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import pk.kj.pasir_kantor_jolanta.model.User;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtUtil {
//    // Creates a strong key for signing tokens
//    private final SecretKey key = Jwts.SIG.HS512.key().build();
//
//    public String generateToken(String email) {
//// Token validity time: 1 hour
//        long expirationMs = 3600000;
//        return Jwts.builder()
//                .subject(email)
//                .issuedAt(new Date()) // 'sub': who owns the token
//                .expiration(new Date(System.currentTimeMillis() + expirationMs)) // 'exp': when it expires
//                .signWith(key)
//                .compact();
//    }
//
//    public String extractUsername(String token) {
//        return Jwts.parser()
//                .verifyWith(key)
//                .build()
//                .parseSignedClaims(token)
//                .getPayload()
//                .getSubject();
//// set the key for signature verification
//// parse token as JWS (JSON Web Signature) // get claims (payload)
//// read 'sub' (email)
//    }
//
//    public boolean validateToken(String token) {
//        try {
//            // if parsing succeeds - token is valid
//            Jwts.parser().verifyWith(key).build().parseSignedClaims(token);
//            return true;
//        } catch (Exception e) {
//            // invalid token (e.g. signature, expired, wrong format)
//            return false;
//        }
//    }

    private static final long EXPIRATION_MS = 3_600_000L;

    private final SecretKey key;

    public JwtUtil(
            @Value("${JWT_SECRET}")
            String jwtSecret
    ) {
        if (jwtSecret == null || jwtSecret.isBlank()) {
            throw new IllegalStateException("JWT secret must be configured");
        }
        if (jwtSecret.getBytes(StandardCharsets.UTF_8).length < 64) {
            throw new IllegalStateException("JWT secret must be at least 64 bytes for HS512");
        }
        this.key = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
    }

    public String generateToken(User user) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", user.getId());
        claims.put("email", user.getEmail());

        return Jwts.builder()
                .claims(claims)
                .subject(user.getEmail())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + EXPIRATION_MS))
                .signWith(key, Jwts.SIG.HS512)
                .compact();
    }

    public Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    public boolean validateToken(String token) {
        try {
            extractAllClaims(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

}
