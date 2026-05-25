package br.com.alunoonline.api.dtos;

import br.com.alunoonline.api.model.Aluno;
import br.com.alunoonline.api.model.Disciplina;
import br.com.alunoonline.api.model.MatriculaAluno;
import br.com.alunoonline.api.model.Professor;

public final class ApiMapper {

    private ApiMapper() {
    }

    public static AlunoResponse toAlunoResponse(Aluno aluno) {
        return new AlunoResponse(aluno.getId(), aluno.getNome(), aluno.getCpf(), aluno.getEmail());
    }

    public static ProfessorResponse toProfessorResponse(Professor professor) {
        return new ProfessorResponse(
            professor.getId(),
            professor.getNome(),
            professor.getEmail(),
            professor.getEspecialidade()
        );
    }

    public static DisciplinaResponse toDisciplinaResponse(Disciplina disciplina) {
        return new DisciplinaResponse(
            disciplina.getId(),
            disciplina.getNome(),
            disciplina.getCodigo(),
            disciplina.getCargaHoraria(),
            disciplina.getProfessor().getId(),
            disciplina.getProfessor().getNome()
        );
    }

    public static MatriculaAlunoResponse toMatriculaAlunoResponse(MatriculaAluno matricula) {
        return new MatriculaAlunoResponse(
            matricula.getId(),
            matricula.getAluno().getId(),
            matricula.getAluno().getNome(),
            matricula.getDisciplina().getId(),
            matricula.getDisciplina().getNome(),
            matricula.getNota1(),
            matricula.getNota2(),
            matricula.getMedia(),
            matricula.getStatus(),
            matricula.getDataMatricula()
        );
    }
}
