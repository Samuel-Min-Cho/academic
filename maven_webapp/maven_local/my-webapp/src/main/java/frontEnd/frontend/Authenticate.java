package frontEnd.frontend;

import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.security.Key;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;

import java.io.UnsupportedEncodingException;
import java.util.AbstractMap;
import java.util.Date;
import java.util.Map.Entry;



/**
 *
 * @author student
 */
public class Authenticate {

    Key key;

    public Authenticate() {
        // Load from env var
       //  String envSecret = System.getenv("JWT_SECTRET");

        // Only for local dev
        String envSecret = "a_very_long_random_string_at_least_32_chars";

        // Create key for each instance
        this.key = Keys.hmacShaKeyFor(envSecret.getBytes(StandardCharsets.UTF_8));
    }

    // issuer = frontend / subject = username
    public String createJWT(String issuer, String subject, long ttlMillis) {
        long nowMillis = System.currentTimeMillis();
        Date now = new Date(nowMillis);

        JwtBuilder builder;
        builder = Jwts.builder()
                .setIssuedAt(now) // time
                .setSubject(subject) // username
                .setIssuer(issuer) // frontend or so
                .signWith(key)
                .setExpiration(new Date(System.currentTimeMillis() + 3600000));

        // add the expiration
        if (ttlMillis > 0) {
            long expMillis = nowMillis + ttlMillis;
            Date exp = new Date(expMillis);
            builder.setExpiration(exp);
        }

        String a = builder.compact();
        System.out.println("builder.compact: "+ a);
        return a;
    }

    // Jwt(Json web TOKEN): (issuer | username | life time)
    // Jwts.parserBuilder to confrim the key
    // Return Entry <boolean, string> : <existence, username>
    public Entry<Boolean, String> verify(String jwt) throws UnsupportedEncodingException {
        // jwt = token
        Jws<Claims> jws = null;
        String username = "";
        System.out.println("I am veryfying! :" + jwt);
        // < Existence, username>
        Entry<Boolean, String> entry = new AbstractMap.SimpleEntry<>(false, "");

        // verify JWT
        try {
            jws = Jwts.parserBuilder() // (1) create builder to config JWT parser
                .setSigningKey(key) // (2) same key created during the initialization of the class
                .setAllowedClockSkewSeconds(300) // Allow 5 minutes difference
                .build() // (3) create actual parser obj with config settings above
                .parseClaimsJws(jwt); // (4) parse jwt / verify using provided key / extract claims / return JWS<Claims> obj

            System.out.println("we can safely trust the JWT");
            username = jws.getBody().getSubject();
            System.out.println(username);

            entry = new AbstractMap.SimpleEntry<>(true, username);
            return entry;

        } catch (JwtException ex) {       // (5)
            System.out.println(" we *cannot* use the JWT as intended by its creator");
            System.out.println(ex);
        }

        return entry;
    }

}
