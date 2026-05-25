package br.com.alunoonline.api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI alunoOnlineOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("Aluno Online API")
                .version("1.0.0")
                .description("API REST com Spring Boot para gestao academica de alunos, professores, disciplinas e matriculas."));
    }
}
