package com.example.em_service_mono.service;

import com.example.em_service_mono.data.entity.Role;
import com.example.em_service_mono.data.entity.User;
import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Service;

import java.security.KeyPair;
import java.security.PublicKey;
import java.sql.Date;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Collections;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class TokenService {

    private final KeyPair keyPair;

    public TokenService(KeyPair keyPair) {
        this.keyPair = keyPair;
    }

    public String generateTokenFor(User user) {
        if (user == null) return null;
        String jwt = Jwts.builder()
                .setSubject(user.getId().toString())
                .claim("roles", getRoleNames(user))
                .setExpiration(Date.valueOf(LocalDate.now().plusDays(DayOfWeek.values().length)))
                .signWith(keyPair.getPrivate())
                .compact();
        return jwt;
    }

    private static Set<String> getRoleNames(User user) {
        Set<Role> roles = user.getRoles();
        if (roles == null) return Collections.emptySet();
        return roles.stream().map(Role::getName).collect(Collectors.toSet());
    }

    public PublicKey getPublicKey() {
        PublicKey publicKey = keyPair.getPublic();
        return publicKey;
    }
}
