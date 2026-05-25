package br.com.alunoonline.api.controller;

import br.com.alunoonline.api.dtos.AlunoResponse;
import br.com.alunoonline.api.dtos.ApiMapper;
import br.com.alunoonline.api.dtos.HistoricoAlunoResponse;
import br.com.alunoonline.api.model.Aluno;
import br.com.alunoonline.api.service.AlunoService;
import br.com.alunoonline.api.service.MatriculaAlunoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alunos")
@RequiredArgsConstructor
@Tag(name = "Alunos", description = "CRUD de alunos e historico academico")
public class AlunoController {

    private final AlunoService alunoService;
    private final MatriculaAlunoService matriculaAlunoService;

    @PostMapping
    @Operation(summary = "Criar aluno", description = "Cadastra um novo aluno validando CPF e email unicos.")
    public ResponseEntity<AlunoResponse> criarAluno(@Valid @RequestBody Aluno aluno) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiMapper.toAlunoResponse(alunoService.criarAluno(aluno)));
    }

    @GetMapping
    @Operation(summary = "Listar alunos", description = "Retorna todos os alunos cadastrados.")
    public ResponseEntity<List<AlunoResponse>> listarTodosAlunos() {
        return ResponseEntity.ok(alunoService.listarTodosAlunos().stream().map(ApiMapper::toAlunoResponse).toList());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar aluno por ID", description = "Retorna um aluno especifico pelo identificador.")
    public ResponseEntity<AlunoResponse> buscarAlunoPorId(@PathVariable Long id) {
        return ResponseEntity.ok(ApiMapper.toAlunoResponse(alunoService.buscarAlunoPorId(id)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar aluno", description = "Atualiza os dados completos de um aluno.")
    public ResponseEntity<AlunoResponse> atualizarAlunoPorId(@PathVariable Long id, @Valid @RequestBody Aluno aluno) {
        return ResponseEntity.ok(ApiMapper.toAlunoResponse(alunoService.atualizarAlunoPorId(id, aluno)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar aluno", description = "Remove um aluno pelo ID.")
    public ResponseEntity<Void> deletarAlunoPorId(@PathVariable Long id) {
        alunoService.deletarAlunoPorId(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/historico")
    @Operation(summary = "Gerar historico academico", description = "Lista disciplinas, notas, media e situacao do aluno.")
    public ResponseEntity<List<HistoricoAlunoResponse>> gerarHistoricoAluno(@PathVariable Long id) {
        return ResponseEntity.ok(matriculaAlunoService.gerarHistoricoAluno(id));
    }
}
