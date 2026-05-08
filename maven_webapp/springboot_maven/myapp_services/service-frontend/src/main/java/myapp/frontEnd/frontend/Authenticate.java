package myapp.frontEnd.frontend;

import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.security.SecureRandom;
import java.util.AbstractMap;
import java.util.Base64;
import java.util.Date;
import java.util.Map.Entry;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;

public class Authenticate {

    private Key key;

    public Authenticate() {
        // Generate a strong random secret for HMAC SHA-256
        byte[] secretBytes = new byte[32]; // 256-bit secret
        SecureRandom random = new SecureRandom();
        random.nextBytes(secretBytes);

        // Optionally encode as Base64 for logging / storage
        String encodedSecret = Base64.getEncoder().encodeToString(secretBytes);
        System.out.println("Generated secret (Base64): " + encodedSecret);

        // Create signing key from secret
        this.key = Keys.hmacShaKeyFor(secretBytes);
    }

    // issuer = frontend / subject = username
    public String createJWT(String issuer, String subject, long ttlMillis) {
        long nowMillis = System.currentTimeMillis();
        Date now = new Date(nowMillis);

        JwtBuilder builder = Jwts.builder()
                .setIssuedAt(now)
                .setSubject(subject)
                .setIssuer(issuer)
                .signWith(key);

        if (ttlMillis > 0) {
            builder.setExpiration(new Date(nowMillis + ttlMillis));
        } else {
            builder.setExpiration(new Date(nowMillis + 3600000)); // default 1 hour
        }

        String token = builder.compact();
        System.out.println("JWT token: " + token);
        return token;
    }

    // Jwt(Json web TOKEN): (issuer | username | life time)
    // Jwts.parserBuilder to confrim the key
    // Return Entry <boolean, string> : <existence, username>
    public Entry<Boolean, String> verify(String jwt) throws UnsupportedEncodingException {
        String username = "";
        Entry<Boolean, String> entry = new AbstractMap.SimpleEntry<>(false, "");

        try {
            Jws<Claims> jws = Jwts.parserBuilder()
                    .setSigningKey(key)
                    .setAllowedClockSkewSeconds(300)
                    .build()
                    .parseClaimsJws(jwt);

            username = jws.getBody().getSubject();
            entry = new AbstractMap.SimpleEntry<>(true, username);
        } catch (JwtException ex) {
            System.out.println("Invalid JWT: " + ex.getMessage());
        }

        return entry;
    }

}
