package br.com.alunoonline.api.service;

import br.com.alunoonline.api.dtos.HistoricoAlunoResponse;
import br.com.alunoonline.api.dtos.MatriculaRequest;
import br.com.alunoonline.api.dtos.NotasRequest;
import br.com.alunoonline.api.enums.StatusMatricula;
import br.com.alunoonline.api.model.Aluno;
import br.com.alunoonline.api.model.Disciplina;
import br.com.alunoonline.api.model.MatriculaAluno;
import br.com.alunoonline.api.repository.MatriculaAlunoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MatriculaAlunoService {

    private static final double MEDIA_APROVACAO = 7.0;

    private final MatriculaAlunoRepository matriculaAlunoRepository;
    private final AlunoService alunoService;
    private final DisciplinaService disciplinaService;

    public MatriculaAluno matricularAluno(MatriculaRequest request) {
        Aluno aluno = alunoService.buscarAlunoPorId(request.alunoId());
        Disciplina disciplina = disciplinaService.buscarDisciplinaPorId(request.disciplinaId());

        matriculaAlunoRepository.findByAlunoIdAndDisciplinaId(request.alunoId(), request.disciplinaId())
            .ifPresent(registro -> { throw new ResponseStatusException(HttpStatus.CONFLICT, "Aluno ja matriculado nessa disciplina"); });

        MatriculaAluno matricula = new MatriculaAluno();
        matricula.setAluno(aluno);
        matricula.setDisciplina(disciplina);
        matricula.setStatus(StatusMatricula.MATRICULADO);
        return matriculaAlunoRepository.save(matricula);
    }

    public List<MatriculaAluno> listarTodasMatriculas() {
        return matriculaAlunoRepository.findAll();
    }

    public MatriculaAluno buscarMatriculaPorId(Long id) {
        return matriculaAlunoRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Matricula nao encontrada"));
    }

    public MatriculaAluno lancarNotas(Long matriculaId, NotasRequest request) {
        MatriculaAluno matricula = buscarMatriculaPorId(matriculaId);

        if (matricula.getStatus() == StatusMatricula.TRANCADO) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nao e possivel lancar notas em matricula trancada");
        }

        double media = (request.nota1() + request.nota2()) / 2.0;
        matricula.setNota1(request.nota1());
        matricula.setNota2(request.nota2());
        matricula.setMedia(media);
        matricula.setStatus(media >= MEDIA_APROVACAO ? StatusMatricula.APROVADO : StatusMatricula.REPROVADO);
        return matriculaAlunoRepository.save(matricula);
    }

    public MatriculaAluno trancarMatricula(Long matriculaId) {
        MatriculaAluno matricula = buscarMatriculaPorId(matriculaId);
        matricula.setStatus(StatusMatricula.TRANCADO);
        return matriculaAlunoRepository.save(matricula);
    }

    public List<HistoricoAlunoResponse> gerarHistoricoAluno(Long alunoId) {
        alunoService.buscarAlunoPorId(alunoId);
        return matriculaAlunoRepository.findByAlunoId(alunoId)
            .stream()
            .map(this::toHistoricoAlunoResponse)
            .toList();
    }

    public List<MatriculaAluno> listarMatriculasPorDisciplina(Long disciplinaId) {
        disciplinaService.buscarDisciplinaPorId(disciplinaId);
        return matriculaAlunoRepository.findByDisciplinaId(disciplinaId);
    }

    private HistoricoAlunoResponse toHistoricoAlunoResponse(MatriculaAluno matricula) {
        return new HistoricoAlunoResponse(
            matricula.getId(),
            matricula.getAluno().getId(),
            matricula.getAluno().getNome(),
            matricula.getDisciplina().getId(),
            matricula.getDisciplina().getNome(),
            matricula.getDisciplina().getProfessor().getNome(),
            matricula.getNota1(),
            matricula.getNota2(),
            matricula.getMedia(),
            matricula.getStatus()
        );
    }
}
