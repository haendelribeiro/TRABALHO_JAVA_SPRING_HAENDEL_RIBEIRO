package br.com.alunoonline.api.service;

import br.com.alunoonline.api.dtos.DisciplinaRequest;
import br.com.alunoonline.api.model.Disciplina;
import br.com.alunoonline.api.model.Professor;
import br.com.alunoonline.api.repository.DisciplinaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DisciplinaService {

    private final DisciplinaRepository disciplinaRepository;
    private final ProfessorService professorService;

    public Disciplina criarDisciplina(DisciplinaRequest request) {
        disciplinaRepository.findByCodigo(request.codigo())
            .ifPresent(registro -> { throw new ResponseStatusException(HttpStatus.CONFLICT, "Codigo da disciplina ja cadastrado"); });

        Professor professor = professorService.buscarProfessorPorId(request.professorId());
        Disciplina disciplina = new Disciplina();
        disciplina.setNome(request.nome());
        disciplina.setCodigo(request.codigo());
        disciplina.setCargaHoraria(request.cargaHoraria());
        disciplina.setProfessor(professor);
        return disciplinaRepository.save(disciplina);
    }

    public List<Disciplina> listarTodasDisciplinas() {
        return disciplinaRepository.findAll();
    }

    public List<Disciplina> listarDisciplinasPorProfessor(Long professorId) {
        professorService.buscarProfessorPorId(professorId);
        return disciplinaRepository.findByProfessorId(professorId);
    }

    public Disciplina buscarDisciplinaPorId(Long id) {
        return disciplinaRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Disciplina nao encontrada"));
    }

    public Disciplina atualizarDisciplinaPorId(Long id, DisciplinaRequest request) {
        Disciplina disciplina = buscarDisciplinaPorId(id);
        disciplinaRepository.findByCodigo(request.codigo())
            .filter(registro -> !registro.getId().equals(id))
            .ifPresent(registro -> { throw new ResponseStatusException(HttpStatus.CONFLICT, "Codigo da disciplina ja cadastrado"); });

        Professor professor = professorService.buscarProfessorPorId(request.professorId());
        disciplina.setNome(request.nome());
        disciplina.setCodigo(request.codigo());
        disciplina.setCargaHoraria(request.cargaHoraria());
        disciplina.setProfessor(professor);
        return disciplinaRepository.save(disciplina);
    }

    public void deletarDisciplinaPorId(Long id) {
        buscarDisciplinaPorId(id);
        disciplinaRepository.deleteById(id);
    }
}
