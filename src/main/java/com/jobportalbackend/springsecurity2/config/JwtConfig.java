package com.jobportalbackend.springsecurity2.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Base64;
import java.util.Date;
import java.util.function.Function;

@Service
public class JwtConfig {

    private final String secretKey;


    public JwtConfig() {
        secretKey = generateSecretKey();
    }



    private String generateSecretKey() {
        try{
            KeyGenerator keyGenerator = KeyGenerator.getInstance("HmacSHA256");
            SecretKey secretKey = keyGenerator.generateKey();
            return Base64.getEncoder().encodeToString(secretKey.getEncoded());
        }
        catch (Exception e){
            throw new RuntimeException("Unable to create secret key");
        }
    }

    public String generateToken(String username) {

        String token= Jwts.builder()
                .subject(username)
                    .issuedAt(new Date())
                        .expiration(new Date(System.currentTimeMillis() * 1000 * 60 * 60))
                            .signWith(getKey())
                                .compact();


        System.out.println(token);
        return token;


    }


    private Key getKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }


    public String extractName(String token) {

        return extractClaim(token,Claims::getSubject);

    }

    private <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaim(token);
        return claimsResolver.apply(claims);
    }

    private Claims extractAllClaim(String token) {
        return Jwts.parser()
                .setSigningKey(getKey())
                .build()
                .parseClaimsJws(token).getBody();


    }




    public boolean validateToken(String token, UserDetails userDetails) {
        final String username = extractName(token);
        return username.equals(userDetails.getUsername()) && !isTokenExpired(token);
    }


    private boolean isTokenExpired(String token) {

        return extractTokenExpiration(token).before(new Date());

    }

    private Date extractTokenExpiration(String token) {

        return extractClaim(token, Claims::getExpiration);
    }
}
