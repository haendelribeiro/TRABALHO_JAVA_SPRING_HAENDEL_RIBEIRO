package br.com.alunoonline.api.dtos;

public record ResumoAcademicoResponse(
    long totalAlunos,
    long totalProfessores,
    long totalDisciplinas,
    long totalMatriculas,
    long totalAprovados,
    long totalReprovados,
    long totalMatriculados,
    long totalTrancados
) {
}
