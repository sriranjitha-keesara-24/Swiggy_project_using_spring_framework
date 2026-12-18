package com.swiggy.Security;

import java.util.Date;
import javax.crypto.SecretKey;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

@Component
public class Jwt_security {

    private long currentTime = 3 * 60000;
    private final String secretKey = "Rahul_Rahul_thatipamula@@@_@@@@2004@@@_Ranjitha_Ranjitha_thatipamula";

    private SecretKey getKey() {
        return Keys.hmacShaKeyFor(
                secretKey.getBytes(java.nio.charset.StandardCharsets.UTF_8));
    }

    public String createJwtToken(String username) {

        long now = System.currentTimeMillis();

        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date(now))
                .setExpiration(new Date(now + currentTime))
                .signWith(getKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    // Validate the token
    public boolean validateToken(String userName, String token) {
        String tokenUsingUserName = getUserNameForToken(token);
        return userName.equals(tokenUsingUserName) && !tokenExpired(token);

    }

    // Get username from token
    public String getUserNameForToken(String token) {

        return Jwts.parserBuilder()
                .setSigningKey(getKey())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    // Check token Expiration
    public boolean tokenExpired(String token) {

        Date expiration = Jwts.parserBuilder()
                .setSigningKey(getKey())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getExpiration();

        return expiration.before(new Date());
    }
}