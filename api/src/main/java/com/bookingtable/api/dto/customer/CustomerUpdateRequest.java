package com.bookingtable.api.dto.customer;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record CustomerUpdateRequest(
        UUID uuid,
        @Size(max = 100) String firstName,
        @Size(max = 100) String lastName,
        @Size @Email String email,
        @Size(max = 20) String phone
) {
}
