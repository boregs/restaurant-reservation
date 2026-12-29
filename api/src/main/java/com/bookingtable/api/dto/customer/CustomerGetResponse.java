package com.bookingtable.api.dto.customer;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

// TODO: check if returning emailIsVerified and date of creation are suitable for the DTO
public record CustomerGetResponse(
        String uuid,
        @NotBlank @NotNull @Size(max = 100) String firstName,
        @NotBlank @Size(max = 100) String lastName,
        @NotBlank @NotNull @Size @Email String email,
        @NotBlank @Size(max = 20) String phone
) {
}
