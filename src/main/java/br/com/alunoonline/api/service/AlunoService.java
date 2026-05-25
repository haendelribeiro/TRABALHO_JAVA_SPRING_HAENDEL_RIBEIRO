package br.com.alunoonline.api.service;

import br.com.alunoonline.api.model.Aluno;
import br.com.alunoonline.api.repository.AlunoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AlunoService {

    private final AlunoRepository alunoRepository;

    public Aluno criarAluno(Aluno aluno) {
        validarCpfEmailUnicos(aluno);
        return alunoRepository.save(aluno);
    }

    public List<Aluno> listarTodosAlunos() {
        return alunoRepository.findAll();
    }

    public Aluno buscarAlunoPorId(Long id) {
        return alunoRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Aluno nao encontrado"));
    }

    public Aluno atualizarAlunoPorId(Long id, Aluno aluno) {
        Aluno alunoParaEditar = buscarAlunoPorId(id);

        alunoRepository.findByCpf(aluno.getCpf())
            .filter(registro -> !registro.getId().equals(id))
            .ifPresent(registro -> { throw new ResponseStatusException(HttpStatus.CONFLICT, "CPF ja cadastrado"); });

        alunoRepository.findByEmail(aluno.getEmail())
            .filter(registro -> !registro.getId().equals(id))
            .ifPresent(registro -> { throw new ResponseStatusException(HttpStatus.CONFLICT, "Email ja cadastrado"); });

        alunoParaEditar.setNome(aluno.getNome());
        alunoParaEditar.setCpf(aluno.getCpf());
        alunoParaEditar.setEmail(aluno.getEmail());
        return alunoRepository.save(alunoParaEditar);
    }

    public void deletarAlunoPorId(Long id) {
        buscarAlunoPorId(id);
        alunoRepository.deleteById(id);
    }

    private void validarCpfEmailUnicos(Aluno aluno) {
        alunoRepository.findByCpf(aluno.getCpf())
            .ifPresent(registro -> { throw new ResponseStatusException(HttpStatus.CONFLICT, "CPF ja cadastrado"); });
        alunoRepository.findByEmail(aluno.getEmail())
            .ifPresent(registro -> { throw new ResponseStatusException(HttpStatus.CONFLICT, "Email ja cadastrado"); });
    }
}
