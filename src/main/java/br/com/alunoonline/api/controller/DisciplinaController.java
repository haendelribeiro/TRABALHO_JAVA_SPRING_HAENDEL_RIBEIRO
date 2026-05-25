package br.com.alunoonline.api.controller;

import br.com.alunoonline.api.dtos.ApiMapper;
import br.com.alunoonline.api.dtos.DisciplinaRequest;
import br.com.alunoonline.api.dtos.DisciplinaResponse;
import br.com.alunoonline.api.service.DisciplinaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/disciplinas")
@RequiredArgsConstructor
@Tag(name = "Disciplinas", description = "CRUD de disciplinas vinculadas a professores")
public class DisciplinaController {

    private final DisciplinaService disciplinaService;

    @PostMapping
    @Operation(summary = "Criar disciplina", description = "Cadastra uma disciplina vinculada a um professor existente.")
    public ResponseEntity<DisciplinaResponse> criarDisciplina(@Valid @RequestBody DisciplinaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiMapper.toDisciplinaResponse(disciplinaService.criarDisciplina(request)));
    }

    @GetMapping
    @Operation(summary = "Listar disciplinas", description = "Lista todas as disciplinas ou filtra por professorId.")
    public ResponseEntity<List<DisciplinaResponse>> listarTodasDisciplinas(@RequestParam(required = false) Long professorId) {
        var disciplinas = professorId != null
            ? disciplinaService.listarDisciplinasPorProfessor(professorId)
            : disciplinaService.listarTodasDisciplinas();
        return ResponseEntity.ok(disciplinas.stream().map(ApiMapper::toDisciplinaResponse).toList());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar disciplina por ID", description = "Retorna uma disciplina especifica pelo identificador.")
    public ResponseEntity<DisciplinaResponse> buscarDisciplinaPorId(@PathVariable Long id) {
        return ResponseEntity.ok(ApiMapper.toDisciplinaResponse(disciplinaService.buscarDisciplinaPorId(id)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar disciplina", description = "Atualiza os dados completos de uma disciplina.")
    public ResponseEntity<DisciplinaResponse> atualizarDisciplinaPorId(@PathVariable Long id, @Valid @RequestBody DisciplinaRequest request) {
        return ResponseEntity.ok(ApiMapper.toDisciplinaResponse(disciplinaService.atualizarDisciplinaPorId(id, request)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar disciplina", description = "Remove uma disciplina pelo ID.")
    public ResponseEntity<Void> deletarDisciplinaPorId(@PathVariable Long id) {
        disciplinaService.deletarDisciplinaPorId(id);
        return ResponseEntity.noContent().build();
    }
}
