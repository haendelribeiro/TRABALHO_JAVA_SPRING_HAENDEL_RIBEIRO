package br.com.alunoonline.api.dtos;

import br.com.alunoonline.api.enums.StatusMatricula;

import java.time.LocalDate;

public record MatriculaAlunoResponse(
    Long id,
    Long alunoId,
    String aluno,
    Long disciplinaId,
    String disciplina,
    Double nota1,
    Double nota2,
    Double media,
    StatusMatricula status,
    LocalDate dataMatricula
) {
}
