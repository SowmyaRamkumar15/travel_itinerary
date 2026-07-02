package com.itinerarytravel.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.function.Function;

@Service
public class JwtService {

    private static final String SECRET_KEY =
            "mySecretKeymySecretKeymySecretKey123456";

    public String extractUsername(
            String token){

        return extractClaim(
                token,
                Claims::getSubject);
    }

    public <T> T extractClaim(
            String token,
            Function<Claims,T> resolver){

        Claims claims=
                extractAllClaims(token);

        return resolver.apply(claims);
    }

    private Claims extractAllClaims(
            String token){

        return Jwts.parser()
                .setSigningKey(SECRET_KEY)
                .parseClaimsJws(token)
                .getBody();
    }

    public String generateToken(
            UserDetails userDetails){

        return Jwts.builder()
                .setSubject(
                        userDetails.getUsername())

                .setIssuedAt(new Date())

                .setExpiration(
                        new Date(
                        System.currentTimeMillis()
                        +86400000))

                .signWith(
                        SignatureAlgorithm.HS256,
                        SECRET_KEY)

                .compact();
    }

    public boolean isTokenValid(
            String token,
            UserDetails userDetails){

        String username=
                extractUsername(token);

        return username.equals(
                userDetails.getUsername());

    }
}