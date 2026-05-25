package com.example.em_service_mono.service;

import com.example.em_service_mono.data.entity.Role;
import com.example.em_service_mono.data.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.Test;

import java.security.KeyPair;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;

class TokenServiceTest {

    @Test
    @SuppressWarnings("unchecked")
    void generateTokenFor_givenUser_returnsTokenWithExpectedClaims() {
        KeyPair keyPair = Keys.keyPairFor(SignatureAlgorithm.RS256);
        TokenService tokenService = new TokenService(keyPair);

        Set<String> roleNames = new HashSet<>();
        roleNames.add("ADMIN");
        roleNames.add("USER");

        Set<Role> roles = roleNames.stream().map(Role::forName).collect(Collectors.toSet());

        User user = new User();
        user.setName("daisy_d");
        user.setId(UUID.randomUUID());
        user.setRoles(roles);

        String jwt = tokenService.generateTokenFor(user);

        Claims jwtClaims = Jwts.parserBuilder()
                .setSigningKey(keyPair.getPublic())
                .build()
                .parseClaimsJws(jwt)
                .getBody();

        UUID actualUserId = UUID.fromString(jwtClaims.getSubject());
        assertThat(actualUserId).isEqualTo(user.getId());
        Iterable<String> actualRoleNames = jwtClaims.get("roles", Iterable.class);
        assertThat(actualRoleNames).containsExactlyInAnyOrderElementsOf(roleNames);
    }

}