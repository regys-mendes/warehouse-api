package com.regysmendes.warehouse_api.dto.response;

import jakarta.validation.constraints.NotBlank;

public record LoginResponseDTO(@NotBlank String token) {
}
