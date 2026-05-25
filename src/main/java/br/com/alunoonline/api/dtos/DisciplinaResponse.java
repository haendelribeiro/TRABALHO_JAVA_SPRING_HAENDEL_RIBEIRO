package br.com.alunoonline.api.dtos;

public record DisciplinaResponse(
    Long id,
    String nome,
    String codigo,
    Integer cargaHoraria,
    Long professorId,
    String professor
) {
}
