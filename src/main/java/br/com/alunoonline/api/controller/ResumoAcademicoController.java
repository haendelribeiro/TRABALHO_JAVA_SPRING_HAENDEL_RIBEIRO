package br.com.alunoonline.api.controller;

import br.com.alunoonline.api.dtos.ResumoAcademicoResponse;
import br.com.alunoonline.api.service.ResumoAcademicoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/resumo")
@RequiredArgsConstructor
@Tag(name = "Resumo Academico", description = "Indicadores gerais da API Aluno Online")
public class ResumoAcademicoController {

    private final ResumoAcademicoService resumoAcademicoService;

    @GetMapping
    @Operation(summary = "Gerar resumo academico", description = "Retorna totais de alunos, professores, disciplinas, matriculas e situacoes academicas.")
    public ResponseEntity<ResumoAcademicoResponse> gerarResumo() {
        return ResponseEntity.ok(resumoAcademicoService.gerarResumo());
    }
}
