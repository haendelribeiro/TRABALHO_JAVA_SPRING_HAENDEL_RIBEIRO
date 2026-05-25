package br.com.alunoonline.api.config;

import br.com.alunoonline.api.dtos.DisciplinaRequest;
import br.com.alunoonline.api.dtos.MatriculaRequest;
import br.com.alunoonline.api.dtos.NotasRequest;
import br.com.alunoonline.api.model.Aluno;
import br.com.alunoonline.api.model.Professor;
import br.com.alunoonline.api.repository.AlunoRepository;
import br.com.alunoonline.api.repository.ProfessorRepository;
import br.com.alunoonline.api.service.AlunoService;
import br.com.alunoonline.api.service.DisciplinaService;
import br.com.alunoonline.api.service.MatriculaAlunoService;
import br.com.alunoonline.api.service.ProfessorService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class DataLoader {

    private final AlunoRepository alunoRepository;
    private final ProfessorRepository professorRepository;

    @Bean
    CommandLineRunner carregarDadosIniciais(
        AlunoService alunoService,
        ProfessorService professorService,
        DisciplinaService disciplinaService,
        MatriculaAlunoService matriculaAlunoService
    ) {
        return args -> {
            if (alunoRepository.count() > 0 || professorRepository.count() > 0) {
                return;
            }

            Aluno maria = alunoService.criarAluno(new Aluno(null, "Maria Silva", "11122233344", "maria.silva@email.com"));
            Aluno joao = alunoService.criarAluno(new Aluno(null, "Joao Santos", "55566677788", "joao.santos@email.com"));
            Aluno ana = alunoService.criarAluno(new Aluno(null, "Ana Costa", "99988877766", "ana.costa@email.com"));

            Professor kelson = professorService.criarProfessor(new Professor(null, "Kelson Almeida", "kelson@programaai.dev", "Backend Java/Spring"));
            Professor wuldson = professorService.criarProfessor(new Professor(null, "Wuldson Franco", "wuldson@uniesp.edu.br", "Banco de Dados"));

            var backend = disciplinaService.criarDisciplina(new DisciplinaRequest("Tecnologias para Back-end I", "BACK1", 60, kelson.getId()));
            var banco = disciplinaService.criarDisciplina(new DisciplinaRequest("Banco de Dados II", "BD2", 60, wuldson.getId()));

            var mat1 = matriculaAlunoService.matricularAluno(new MatriculaRequest(maria.getId(), backend.getId()));
            var mat2 = matriculaAlunoService.matricularAluno(new MatriculaRequest(joao.getId(), backend.getId()));
            matriculaAlunoService.matricularAluno(new MatriculaRequest(ana.getId(), banco.getId()));

            matriculaAlunoService.lancarNotas(mat1.getId(), new NotasRequest(8.0, 9.0));
            matriculaAlunoService.lancarNotas(mat2.getId(), new NotasRequest(5.5, 6.0));
        };
    }
}
