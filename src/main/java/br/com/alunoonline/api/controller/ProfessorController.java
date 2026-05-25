package br.com.alunoonline.api.controller;

import br.com.alunoonline.api.dtos.ApiMapper;
import br.com.alunoonline.api.dtos.ProfessorResponse;
import br.com.alunoonline.api.model.Professor;
import br.com.alunoonline.api.service.ProfessorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/professores")
@RequiredArgsConstructor
@Tag(name = "Professores", description = "CRUD de professores")
public class ProfessorController {

    private final ProfessorService professorService;

    @PostMapping
    @Operation(summary = "Criar professor", description = "Cadastra um novo professor validando email unico.")
    public ResponseEntity<ProfessorResponse> criarProfessor(@Valid @RequestBody Professor professor) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiMapper.toProfessorResponse(professorService.criarProfessor(professor)));
    }

    @GetMapping
    @Operation(summary = "Listar professores", description = "Retorna todos os professores cadastrados.")
    public ResponseEntity<List<ProfessorResponse>> listarTodosProfessores() {
        return ResponseEntity.ok(professorService.listarTodosProfessores().stream().map(ApiMapper::toProfessorResponse).toList());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar professor por ID", description = "Retorna um professor especifico pelo identificador.")
    public ResponseEntity<ProfessorResponse> buscarProfessorPorId(@PathVariable Long id) {
        return ResponseEntity.ok(ApiMapper.toProfessorResponse(professorService.buscarProfessorPorId(id)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar professor", description = "Atualiza os dados completos de um professor.")
    public ResponseEntity<ProfessorResponse> atualizarProfessorPorId(@PathVariable Long id, @Valid @RequestBody Professor professor) {
        return ResponseEntity.ok(ApiMapper.toProfessorResponse(professorService.atualizarProfessorPorId(id, professor)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar professor", description = "Remove um professor pelo ID.")
    public ResponseEntity<Void> deletarProfessorPorId(@PathVariable Long id) {
        professorService.deletarProfessorPorId(id);
        return ResponseEntity.noContent().build();
    }
}
