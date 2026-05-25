package br.com.alunoonline.api.dtos;

import jakarta.validation.constraints.NotNull;

public record MatriculaRequest(
    @NotNull Long alunoId,
    @NotNull Long disciplinaId
) {
}
