package com.example.em_service_mono.data.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@EqualsAndHashCode
public class LoginUserRequestDto {

    @NotBlank
    private String username;
    @NotBlank
    private String password;
}
