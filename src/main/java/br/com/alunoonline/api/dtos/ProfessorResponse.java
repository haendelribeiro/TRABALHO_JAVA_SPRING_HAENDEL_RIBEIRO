package br.com.alunoonline.api.dtos;

public record ProfessorResponse(
    Long id,
    String nome,
    String email,
    String especialidade
) {
}
