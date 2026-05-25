package br.com.alunoonline.api.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record DisciplinaRequest(
    @NotBlank String nome,
    @NotBlank String codigo,
    @NotNull @Positive Integer cargaHoraria,
    @NotNull Long professorId
) {
}
