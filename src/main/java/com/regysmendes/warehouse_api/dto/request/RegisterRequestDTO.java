package com.regysmendes.warehouse_api.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequestDTO(@NotBlank(message = "Required Company name") String companyName,
                                 @NotBlank(message = "Required username") String name,
                                 @NotBlank(message = "Required e-mail") @Email String email,
                                 @NotBlank(message = "Required password") @Size(min = 8, max = 72) String password) {
}
