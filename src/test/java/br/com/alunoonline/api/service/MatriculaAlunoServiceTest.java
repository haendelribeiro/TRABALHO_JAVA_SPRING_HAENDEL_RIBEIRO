package br.com.alunoonline.api.service;

import br.com.alunoonline.api.dtos.DisciplinaRequest;
import br.com.alunoonline.api.dtos.MatriculaRequest;
import br.com.alunoonline.api.dtos.NotasRequest;
import br.com.alunoonline.api.enums.StatusMatricula;
import br.com.alunoonline.api.model.Aluno;
import br.com.alunoonline.api.model.Professor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class MatriculaAlunoServiceTest {

    @Autowired
    private AlunoService alunoService;

    @Autowired
    private ProfessorService professorService;

    @Autowired
    private DisciplinaService disciplinaService;

    @Autowired
    private MatriculaAlunoService matriculaAlunoService;

    @Test
    void deveAprovarAlunoQuandoMediaForMaiorOuIgualASete() {
        var aluno = alunoService.criarAluno(new Aluno(null, "Aluno Teste A", "10000000001", "aluno.a@email.com"));
        var professor = professorService.criarProfessor(new Professor(null, "Professor A", "professor.a@email.com", "Java"));
        var disciplina = disciplinaService.criarDisciplina(new DisciplinaRequest("Backend Teste A", "BACK-A", 60, professor.getId()));
        var matricula = matriculaAlunoService.matricularAluno(new MatriculaRequest(aluno.getId(), disciplina.getId()));

        var resultado = matriculaAlunoService.lancarNotas(matricula.getId(), new NotasRequest(8.0, 7.0));

        assertEquals(7.5, resultado.getMedia());
        assertEquals(StatusMatricula.APROVADO, resultado.getStatus());
    }

    @Test
    void deveReprovarAlunoQuandoMediaForMenorQueSete() {
        var aluno = alunoService.criarAluno(new Aluno(null, "Aluno Teste R", "10000000002", "aluno.r@email.com"));
        var professor = professorService.criarProfessor(new Professor(null, "Professor R", "professor.r@email.com", "Java"));
        var disciplina = disciplinaService.criarDisciplina(new DisciplinaRequest("Backend Teste R", "BACK-R", 60, professor.getId()));
        var matricula = matriculaAlunoService.matricularAluno(new MatriculaRequest(aluno.getId(), disciplina.getId()));

        var resultado = matriculaAlunoService.lancarNotas(matricula.getId(), new NotasRequest(5.0, 6.0));

        assertEquals(5.5, resultado.getMedia());
        assertEquals(StatusMatricula.REPROVADO, resultado.getStatus());
    }

    @Test
    void deveImpedirMatriculaDuplicada() {
        var aluno = alunoService.criarAluno(new Aluno(null, "Aluno Teste D", "10000000003", "aluno.d@email.com"));
        var professor = professorService.criarProfessor(new Professor(null, "Professor D", "professor.d@email.com", "Java"));
        var disciplina = disciplinaService.criarDisciplina(new DisciplinaRequest("Backend Teste D", "BACK-D", 60, professor.getId()));
        var request = new MatriculaRequest(aluno.getId(), disciplina.getId());

        matriculaAlunoService.matricularAluno(request);

        assertThrows(ResponseStatusException.class, () -> matriculaAlunoService.matricularAluno(request));
    }
}
