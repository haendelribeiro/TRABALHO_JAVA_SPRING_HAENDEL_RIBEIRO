package br.com.alunoonline.api.dtos;

import br.com.alunoonline.api.enums.StatusMatricula;

public record HistoricoAlunoResponse(
    Long matriculaId,
    Long alunoId,
    String aluno,
    Long disciplinaId,
    String disciplina,
    String professor,
    Double nota1,
    Double nota2,
    Double media,
    StatusMatricula status
) {
}
