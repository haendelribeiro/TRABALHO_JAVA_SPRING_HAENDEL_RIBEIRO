package br.com.alunoonline.api.service;

import br.com.alunoonline.api.dtos.ResumoAcademicoResponse;
import br.com.alunoonline.api.enums.StatusMatricula;
import br.com.alunoonline.api.repository.AlunoRepository;
import br.com.alunoonline.api.repository.DisciplinaRepository;
import br.com.alunoonline.api.repository.MatriculaAlunoRepository;
import br.com.alunoonline.api.repository.ProfessorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ResumoAcademicoService {

    private final AlunoRepository alunoRepository;
    private final ProfessorRepository professorRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final MatriculaAlunoRepository matriculaAlunoRepository;

    public ResumoAcademicoResponse gerarResumo() {
        return new ResumoAcademicoResponse(
            alunoRepository.count(),
            professorRepository.count(),
            disciplinaRepository.count(),
            matriculaAlunoRepository.count(),
            matriculaAlunoRepository.countByStatus(StatusMatricula.APROVADO),
            matriculaAlunoRepository.countByStatus(StatusMatricula.REPROVADO),
            matriculaAlunoRepository.countByStatus(StatusMatricula.MATRICULADO),
            matriculaAlunoRepository.countByStatus(StatusMatricula.TRANCADO)
        );
    }
}
