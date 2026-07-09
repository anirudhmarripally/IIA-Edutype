package com.IIA.UtilSecurity;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.IIA.Models.AdminUser;
import com.IIA.Models.VendorEnquiry;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;

@Component
public class JwtTokenProvider {

    private static final String SECRET_KEY = "your_super_secret_key_your_super_secret_key";
    private static final long EXPIRATION_TIME = 1000 * 60 * 60 * 10; // 10 hours

    private final Key key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());

    // ✅ Generate token for both Vendor/Employee and Admin types
    public String generateToken(Authentication authentication) {
        Object principal = authentication.getPrincipal();

        Map<String, Object> claims = new HashMap<>();
        String username;

        if (principal instanceof CustomUserDetails userDetails) {
            VendorEnquiry user = userDetails.getVendorEnquiry();
            claims.put("role", user.getRole().name()); // VENDOR or EMPLOYEE
            claims.put("id", user.getVendorId());
            claims.put("parentid", user.getParentId());
            username = user.getUsername();

        } else if (principal instanceof AdminUser adminUser) {
            String role = (adminUser.getParentId() == null)
                        ? "SUPER_DUPER_ADMIN"
                        : "SUPER_ADMIN";
            claims.put("role", role);
            claims.put("id", adminUser.getId());
            claims.put("parentid", adminUser.getParentId());
            username = adminUser.getUsername();

        } else {
            throw new RuntimeException("Unsupported principal type in generateToken: " + principal.getClass().getName());
        }

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }


    // ✅ Validate token using username and expiration
    public boolean validateToken(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    // ✅ Validate structure + signature (optional variant)
    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
            return true;
        } catch (Exception ex) {
            return false;
        }
    }

    // ✅ Extract username from token
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public String getUsername(String token) {
        return extractUsername(token);
    }

    public boolean isTokenExpired(String token) {
        return extractClaim(token, Claims::getExpiration).before(new Date());
    }

    // ✅ Generic claim extractor
    private <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    public String extractRole(String token) {
        return extractAllClaims(token).get("role", String.class);
    }

    public Long extractId(String token) {
        return extractAllClaims(token).get("id", Long.class);
    }

    public Long extractParentId(String token) {
        return extractAllClaims(token).get("parentid", Long.class);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // ✅ Extract token from Authorization header
    public String resolveToken(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }
}
