package com.example.em_service_mono.service;

import com.example.em_service_mono.data.authentication.UserAuthenticationToken;
import com.example.em_service_mono.data.authentication.UserDtoAuthenticationToken;
import com.example.em_service_mono.data.dto.request.LoginUserRequestDto;
import com.example.em_service_mono.data.entity.User;
import com.example.em_service_mono.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.BDDMockito.given;

@ExtendWith(MockitoExtension.class)
public class AuthenticationManagerTest {

    @Mock
    UserRepository userRepository;
    @Mock
    PasswordEncoder passwordEncoder;
    UserAuthenticationManager authenticationManager;

    @BeforeEach
    void setUp() {
        authenticationManager = UserAuthenticationManager.of(userRepository, passwordEncoder);
    }

    @Test
    void authenticate_givenNonExistingUser_throwsAuthenticationException() {
        LoginUserRequestDto loginDto = new LoginUserRequestDto();
        loginDto.setUsername("mystery_man");
        loginDto.setPassword("12345678");

        given(userRepository.findByName(loginDto.getUsername())).willReturn(Optional.empty());

        Authentication authentication = UserDtoAuthenticationToken.from(loginDto);

        assertThatThrownBy(() -> authenticationManager.authenticate(authentication)).isInstanceOf(AuthenticationException.class);
    }

    @Test
    void authenticate_withExistingUser_butWrongPassword_throwsAuthenticationException() {
        User user = new User();
        user.setName("minnie_m");
        user.setPassword("real_password");

        LoginUserRequestDto loginDto = new LoginUserRequestDto();
        loginDto.setUsername(user.getName());
        loginDto.setPassword("fake_password");

        given(userRepository.findByName(loginDto.getUsername())).willReturn(Optional.of(user));
        given(passwordEncoder.matches(loginDto.getPassword(), user.getPassword())).willReturn(false);

        Authentication authentication = UserDtoAuthenticationToken.from(loginDto);

        assertThatThrownBy(() -> authenticationManager.authenticate(authentication)).isInstanceOf(AuthenticationException.class);
    }

    @Test
    void authenticate_withExistingUser_withCorrectPassword_authenticates() {
        User user = new User();
        user.setName("minnie_m");
        user.setPassword("real_password");

        LoginUserRequestDto loginDto = new LoginUserRequestDto();
        loginDto.setUsername(user.getName());
        loginDto.setPassword(user.getPassword());

        given(userRepository.findByName(loginDto.getUsername())).willReturn(Optional.of(user));
        given(passwordEncoder.matches(loginDto.getPassword(), user.getPassword())).willReturn(true);

        Authentication passedAuthentication = UserDtoAuthenticationToken.from(loginDto);
        Authentication expectedAuthentication = UserAuthenticationToken.from(user);

        assertThat(authenticationManager.authenticate(passedAuthentication)).isEqualTo(expectedAuthentication);
    }
}
