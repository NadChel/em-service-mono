package com.example.em_service_mono.data.authentication;

import com.example.em_service_mono.data.entity.User;
import org.jspecify.annotations.NonNull;
import org.springframework.security.authentication.AbstractAuthenticationToken;

import java.util.Objects;

public class UserAuthenticationToken extends AbstractAuthenticationToken {

    private final User user;

    private UserAuthenticationToken(@NonNull User user) {
        super(user.getRoles());
        Objects.requireNonNull(user);
        this.user = user;
        setAuthenticated(true);
    }

    public static UserAuthenticationToken from(User user) {
        return new UserAuthenticationToken(user);
    }

    @Override
    public Object getCredentials() {
        return user.getPassword();
    }

    @Override
    public Object getPrincipal() {
        return user;
    }
}
