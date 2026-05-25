package br.com.alunoonline.api.dtos;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public record NotasRequest(
    @NotNull @DecimalMin("0.0") @DecimalMax("10.0") Double nota1,
    @NotNull @DecimalMin("0.0") @DecimalMax("10.0") Double nota2
) {
}
