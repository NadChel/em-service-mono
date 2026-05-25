package com.example.em_service_mono.controller;

import com.example.em_service_mono.data.authentication.UserAuthenticationToken;
import com.example.em_service_mono.data.authentication.UserDtoAuthenticationToken;
import com.example.em_service_mono.data.dto.request.LoginUserRequestDto;
import com.example.em_service_mono.data.entity.User;
import com.example.em_service_mono.service.TokenService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import tools.jackson.databind.ObjectMapper;

import static org.mockito.BDDMockito.given;

@WebMvcTest(controllers = TokenController.class)
@AutoConfigureMockMvc(addFilters = false)
@ExtendWith(MockitoExtension.class)
class TokenControllerTest {

    @Autowired
    MockMvcTester mvcTester;
    @Autowired
    ObjectMapper objectMapper;
    @MockitoBean
    TokenService tokenService;
    @MockitoBean
    AuthenticationManager authenticationManager;

    @Test
    void logIn_givenCorrectDto_authenticatesAndReturns200WithToken() {
        LoginUserRequestDto userDto = new LoginUserRequestDto();
        userDto.setUsername("goofus_d");
        userDto.setPassword("12345678");

        User user = new User();
        user.setName(userDto.getUsername());

        Authentication passedAuthentication = UserDtoAuthenticationToken.from(userDto);
        Authentication returnedAuthentication = UserAuthenticationToken.from(user);
        given(authenticationManager.authenticate(passedAuthentication)).willReturn(returnedAuthentication);

        String jwt = "json.web.token";
        given(tokenService.generateTokenFor(user)).willReturn(jwt);

        mvcTester.post().uri("/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(userDto))
                .exchange()
                .assertThat()
                .hasStatusOk()
                .bodyText()
                .isEqualTo(jwt);
    }
}