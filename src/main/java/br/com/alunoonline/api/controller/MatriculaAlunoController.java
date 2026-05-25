package br.com.alunoonline.api.controller;

import br.com.alunoonline.api.dtos.ApiMapper;
import br.com.alunoonline.api.dtos.MatriculaAlunoResponse;
import br.com.alunoonline.api.dtos.MatriculaRequest;
import br.com.alunoonline.api.dtos.NotasRequest;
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
@RequestMapping("/matriculas")
@RequiredArgsConstructor
@Tag(name = "Matriculas", description = "Matricula de alunos, lancamento de notas e situacao academica")
public class MatriculaAlunoController {

    private final MatriculaAlunoService matriculaAlunoService;

    @PostMapping
    @Operation(summary = "Matricular aluno", description = "Matricula um aluno em uma disciplina, impedindo duplicidade.")
    public ResponseEntity<MatriculaAlunoResponse> matricularAluno(@Valid @RequestBody MatriculaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiMapper.toMatriculaAlunoResponse(matriculaAlunoService.matricularAluno(request)));
    }

    @GetMapping
    @Operation(summary = "Listar matriculas", description = "Lista todas as matriculas ou filtra por disciplinaId.")
    public ResponseEntity<List<MatriculaAlunoResponse>> listarTodasMatriculas(@RequestParam(required = false) Long disciplinaId) {
        var matriculas = disciplinaId != null
            ? matriculaAlunoService.listarMatriculasPorDisciplina(disciplinaId)
            : matriculaAlunoService.listarTodasMatriculas();
        return ResponseEntity.ok(matriculas.stream().map(ApiMapper::toMatriculaAlunoResponse).toList());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar matricula por ID", description = "Retorna uma matricula especifica pelo identificador.")
    public ResponseEntity<MatriculaAlunoResponse> buscarMatriculaPorId(@PathVariable Long id) {
        return ResponseEntity.ok(ApiMapper.toMatriculaAlunoResponse(matriculaAlunoService.buscarMatriculaPorId(id)));
    }

    @PatchMapping("/{id}/notas")
    @Operation(summary = "Lancar notas", description = "Lanca nota1 e nota2, calcula media e atualiza status para APROVADO ou REPROVADO.")
    public ResponseEntity<MatriculaAlunoResponse> lancarNotas(@PathVariable Long id, @Valid @RequestBody NotasRequest request) {
        return ResponseEntity.ok(ApiMapper.toMatriculaAlunoResponse(matriculaAlunoService.lancarNotas(id, request)));
    }

    @PatchMapping("/{id}/trancar")
    @Operation(summary = "Trancar matricula", description = "Atualiza a situacao da matricula para TRANCADO.")
    public ResponseEntity<MatriculaAlunoResponse> trancarMatricula(@PathVariable Long id) {
        return ResponseEntity.ok(ApiMapper.toMatriculaAlunoResponse(matriculaAlunoService.trancarMatricula(id)));
    }
}
