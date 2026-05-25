package com.example.em_service_mono.data.authentication;

import com.example.em_service_mono.data.dto.request.LoginUserRequestDto;
import lombok.EqualsAndHashCode;
import org.springframework.security.authentication.AbstractAuthenticationToken;

import java.util.Collections;
import java.util.Objects;

@EqualsAndHashCode(callSuper = false)
public class UserDtoAuthenticationToken extends AbstractAuthenticationToken {

    private final LoginUserRequestDto userDto;

    private UserDtoAuthenticationToken(LoginUserRequestDto userDto) {
        super(Collections.emptyList());
        Objects.requireNonNull(userDto);
        this.userDto = userDto;
    }

    public static UserDtoAuthenticationToken from(LoginUserRequestDto userDto) {
        return new UserDtoAuthenticationToken(userDto);
    }

    @Override
    public Object getCredentials() {
        return userDto.getPassword();
    }

    @Override
    public Object getPrincipal() {
        return userDto;
    }
}
