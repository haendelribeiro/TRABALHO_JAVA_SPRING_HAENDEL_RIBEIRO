package br.com.alunoonline.api.service;

import br.com.alunoonline.api.model.Professor;
import br.com.alunoonline.api.repository.ProfessorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProfessorService {

    private final ProfessorRepository professorRepository;

    public Professor criarProfessor(Professor professor) {
        professorRepository.findByEmail(professor.getEmail())
            .ifPresent(registro -> { throw new ResponseStatusException(HttpStatus.CONFLICT, "Email ja cadastrado"); });
        return professorRepository.save(professor);
    }

    public List<Professor> listarTodosProfessores() {
        return professorRepository.findAll();
    }

    public Professor buscarProfessorPorId(Long id) {
        return professorRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Professor nao encontrado"));
    }

    public Professor atualizarProfessorPorId(Long id, Professor professor) {
        Professor professorParaEditar = buscarProfessorPorId(id);
        professorRepository.findByEmail(professor.getEmail())
            .filter(registro -> !registro.getId().equals(id))
            .ifPresent(registro -> { throw new ResponseStatusException(HttpStatus.CONFLICT, "Email ja cadastrado"); });

        professorParaEditar.setNome(professor.getNome());
        professorParaEditar.setEmail(professor.getEmail());
        professorParaEditar.setEspecialidade(professor.getEspecialidade());
        return professorRepository.save(professorParaEditar);
    }

    public void deletarProfessorPorId(Long id) {
        buscarProfessorPorId(id);
        professorRepository.deleteById(id);
    }
}
