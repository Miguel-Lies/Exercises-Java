package com.hexagonal.architecture.adapters.output.security;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@RequiredArgsConstructor
@Component
public class AccessToken {

    @Value(value = "${jwt.expiration}")
    private Long expiration;

    @Value(value = "${jwt.key}")
    private String key;

    public String generateToken(Authentication authentication){
        UserDetails user=(UserDetails) authentication.getPrincipal();

        return buildToken(user.getUsername());
    }

    public String buildToken(String username){
        Date now=new Date();
        Date expirationDate=new Date(now.getTime()+expiration);
        return Jwts
                .builder()
                .subject(username)
                .issuedAt(now)
                .expiration(expirationDate)
                .signWith(getSignKey())
                .compact();
    }

    private SecretKey getSignKey(){
        return Keys.hmacShaKeyFor(key.getBytes());
    }

    public boolean isTokenValid(String token){
        try {
            getClaims(token);
            return true;
        } catch (Exception e) {

            return false;
        }
    }

    public Claims getClaims(String token){
        return Jwts
                .parser()
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String getUsername(String token){
        return getClaims(token).getSubject();
    }


}
