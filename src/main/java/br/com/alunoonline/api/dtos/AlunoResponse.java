package br.com.alunoonline.api.dtos;

public record AlunoResponse(
    Long id,
    String nome,
    String cpf,
    String email
) {
}
