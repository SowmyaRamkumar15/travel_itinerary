package com.itinerarytravel.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.util.Date;

public class JwtUtil {

    private static final String SECRET =
            "ItineraryTravelPlannerSecretKey";

    private static final long EXPIRATION =
            86400000;

    private JwtUtil() {
    }

    public static String generateToken(
            String username) {

        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(
                        new Date(
                                System.currentTimeMillis()
                                        + EXPIRATION))
                .signWith(
                        SignatureAlgorithm.HS256,
                        SECRET)
                .compact();

    }

    public static String extractUsername(
            String token) {

        Claims claims =
                Jwts.parser()
                        .setSigningKey(SECRET)
                        .parseClaimsJws(token)
                        .getBody();

        return claims.getSubject();

    }

}