package com.example.em_service_mono.service;

import com.example.em_service_mono.data.authentication.UserAuthenticationToken;
import com.example.em_service_mono.data.dto.request.LoginUserRequestDto;
import com.example.em_service_mono.data.entity.User;
import com.example.em_service_mono.repository.UserRepository;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;

public class UserAuthenticationManager implements AuthenticationManager {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    private UserAuthenticationManager(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public static UserAuthenticationManager of(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return new UserAuthenticationManager(userRepository, passwordEncoder);
    }

    @Override
    @NonNull
    public Authentication authenticate(@Nullable Authentication authentication) {
        if (authentication == null) throw badCredentials();
        LoginUserRequestDto principal = (LoginUserRequestDto) authentication.getPrincipal();
        if (principal == null) throw badCredentials();
        User user = toValidatedUser(principal);
        return UserAuthenticationToken.from(user);
    }

    private User toValidatedUser(LoginUserRequestDto userRequestDto) {
        String username = userRequestDto.getUsername();
        User user = userRepository.findByName(username).orElseThrow(this::badCredentials);
        boolean passwordMatches = passwordEncoder.matches(userRequestDto.getPassword(), user.getPassword());
        if (!passwordMatches) throw badCredentials();
        return user;
    }

    private BadCredentialsException badCredentials() {
        String message = "No such user or the provided password is incorrect";
        return new BadCredentialsException(message);
    }
}
