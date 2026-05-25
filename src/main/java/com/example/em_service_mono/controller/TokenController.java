package com.example.em_service_mono.controller;

import com.example.em_service_mono.data.authentication.UserDtoAuthenticationToken;
import com.example.em_service_mono.data.dto.request.LoginUserRequestDto;
import com.example.em_service_mono.data.entity.User;
import com.example.em_service_mono.service.TokenService;
import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.security.interfaces.RSAPublicKey;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class TokenController {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    @Operation(requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(content = @Content(schema = @Schema(implementation = LoginUserRequestDto.class)), required = true),
            description = "Performs user login.")
    @ApiResponse(responseCode = "200", content = @Content(mediaType = "text/plain"), description = "A signed JWT.")
    @ApiResponse(responseCode = "422", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProblemDetail.class)), description = "If either `username` or `password` is not provided.")
    @ApiResponse(responseCode = "401", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProblemDetail.class)), description = "If `password` does not match `username`.")
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody @Valid LoginUserRequestDto loginDto) {
        Authentication requestAuthentication = UserDtoAuthenticationToken.from(loginDto);
        Authentication validatedAuthentication = authenticationManager.authenticate(requestAuthentication);
        User user = (User) validatedAuthentication.getPrincipal();
        String jwt = tokenService.generateTokenFor(user);
        return ResponseEntity.ok(jwt);
    }

    @Hidden
    @GetMapping("/oauth2/jwks")
    public ResponseEntity<Map<String, Object>> jwks() {
        RSAPublicKey publicKey = (RSAPublicKey) tokenService.getPublicKey();
        JWKSet jwkSet = new JWKSet(new RSAKey.Builder(publicKey).build());
        return ResponseEntity.ok(jwkSet.toJSONObject());
    }
}
