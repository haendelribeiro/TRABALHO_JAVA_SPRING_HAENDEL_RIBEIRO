# Relatorio Completo - Aluno Online com Java Spring Boot

Aluno: Haendel Ribeiro  
Disciplina: Tecnologias para Back-end I / Java Spring  
Projeto: Aluno Online - API REST com Spring Boot

## 1. Visao Geral

O projeto desenvolvido e uma API REST chamada Aluno Online. Ela foi baseada no guia da disciplina disponibilizado em:

```text
https://aluno-online-uniesp-guia.vercel.app
```

A ideia principal e construir um backend academico capaz de gerenciar alunos, professores, disciplinas e matriculas.

O sistema usa Java 21, Spring Boot, Spring Data JPA, PostgreSQL e Swagger. A organizacao segue a arquitetura em camadas ensinada nas aulas:

- Model
- Repository
- Service
- Controller
- DTOs
- Enums
- Config

## 2. Objetivo do Projeto

O objetivo e criar uma API REST para controlar um sistema academico simples, permitindo:

- Cadastrar alunos.
- Cadastrar professores.
- Cadastrar disciplinas vinculadas a professores.
- Matricular alunos em disciplinas.
- Lancar notas.
- Calcular media.
- Definir status da matricula.
- Gerar historico academico do aluno.

O foco do trabalho e demonstrar conhecimento de backend com Spring Boot, API REST, HTTP, persistencia com JPA e organizacao em camadas.

## 3. Tecnologias Utilizadas

### Java 21

Linguagem principal do projeto. O guia da disciplina recomenda Java 21.

### Spring Boot

Framework usado para criar a aplicacao backend de forma produtiva, com autoconfiguracao e estrutura pronta para API REST.

### Spring Web

Modulo usado para criar controllers e endpoints HTTP.

### Spring Data JPA

Modulo usado para acessar o banco de dados por meio de repositories, sem precisar escrever SQL manual para operacoes basicas.

### PostgreSQL

Banco de dados relacional usado para armazenar alunos, professores, disciplinas e matriculas.

### Maven

Gerenciador de dependencias e build do projeto.

### Lombok

Biblioteca usada para reduzir codigo repetitivo, como getters, setters e construtores.

### Swagger/OpenAPI

Ferramenta usada para documentar e testar os endpoints da API pelo navegador.

### Docker

Usado para subir o PostgreSQL de forma simples.

## 4. Estrutura do Projeto

A estrutura principal esta em:

```text
src/main/java/br/com/alunoonline/api/
```

Pacotes:

```text
config/
controller/
dtos/
enums/
model/
repository/
service/
```

Essa estrutura segue o padrao explicado no guia da disciplina.

## 5. Camada Model

A camada `model` contem as entidades JPA, ou seja, as classes Java que representam tabelas no banco de dados.

### 5.1 Aluno

Arquivo:

```text
model/Aluno.java
```

Representa a tabela `aluno`.

Campos:

- `id`
- `nome`
- `cpf`
- `email`

Anotacoes principais:

- `@Entity`: informa que a classe e uma entidade do banco.
- `@Table`: define o nome da tabela.
- `@Id`: define a chave primaria.
- `@GeneratedValue`: gera o ID automaticamente.
- `@Column(unique = true)`: impede CPF/email repetidos no banco.
- `@NotBlank` e `@Email`: validacoes.

### 5.2 Professor

Arquivo:

```text
model/Professor.java
```

Representa a tabela `professor`.

Campos:

- `id`
- `nome`
- `email`
- `especialidade`

Usado para vincular professores a disciplinas.

### 5.3 Disciplina

Arquivo:

```text
model/Disciplina.java
```

Representa a tabela `disciplina`.

Campos:

- `id`
- `nome`
- `codigo`
- `cargaHoraria`
- `professor`

Relacionamento:

```java
@ManyToOne
private Professor professor;
```

Isso significa que muitas disciplinas podem pertencer a um professor.

### 5.4 MatriculaAluno

Arquivo:

```text
model/MatriculaAluno.java
```

Representa a matricula de um aluno em uma disciplina.

Campos:

- `id`
- `aluno`
- `disciplina`
- `nota1`
- `nota2`
- `media`
- `status`
- `dataMatricula`

Relacionamentos:

```java
@ManyToOne
private Aluno aluno;

@ManyToOne
private Disciplina disciplina;
```

Isso significa que um aluno pode ter varias matriculas e uma disciplina pode ter varios alunos matriculados.

## 6. Enum

Arquivo:

```text
enums/StatusMatricula.java
```

Valores:

- `MATRICULADO`
- `APROVADO`
- `REPROVADO`
- `TRANCADO`

O enum evita usar texto solto no codigo e deixa o status padronizado.

## 7. Camada Repository

A camada `repository` conversa com o banco de dados.

Cada repository herda de `JpaRepository`, ganhando metodos prontos como:

- `save`
- `findAll`
- `findById`
- `deleteById`

Repositories criados:

- `AlunoRepository`
- `ProfessorRepository`
- `DisciplinaRepository`
- `MatriculaAlunoRepository`

Exemplo:

```java
public interface AlunoRepository extends JpaRepository<Aluno, Long> {
    Optional<Aluno> findByCpf(String cpf);
    Optional<Aluno> findByEmail(String email);
}
```

Esse repository tem metodos personalizados para buscar por CPF e email.

## 8. Camada Service

A camada `service` contem as regras de negocio.

Essa e uma das partes mais importantes do projeto, porque o controller nao deve acessar diretamente o repository.

Services criados:

- `AlunoService`
- `ProfessorService`
- `DisciplinaService`
- `MatriculaAlunoService`

### 8.1 AlunoService

Responsavel por:

- Criar aluno.
- Listar alunos.
- Buscar aluno por ID.
- Atualizar aluno.
- Deletar aluno.
- Validar CPF unico.
- Validar email unico.

### 8.2 ProfessorService

Responsavel por:

- Criar professor.
- Listar professores.
- Buscar professor por ID.
- Atualizar professor.
- Deletar professor.
- Validar email unico.

### 8.3 DisciplinaService

Responsavel por:

- Criar disciplina.
- Listar disciplinas.
- Buscar disciplina por ID.
- Atualizar disciplina.
- Deletar disciplina.
- Buscar disciplinas por professor.
- Validar se o professor existe.
- Validar codigo unico da disciplina.

### 8.4 MatriculaAlunoService

Responsavel por:

- Matricular aluno em disciplina.
- Impedir matricula duplicada.
- Lancar notas.
- Calcular media.
- Atualizar status para aprovado ou reprovado.
- Trancar matricula.
- Gerar historico academico.

Regra de media:

```text
media = (nota1 + nota2) / 2
```

Regra de status:

- Media maior ou igual a 7: `APROVADO`
- Media menor que 7: `REPROVADO`
- Sem notas: `MATRICULADO`
- Trancada: `TRANCADO`

## 9. Camada Controller

A camada `controller` recebe as requisicoes HTTP.

Controllers criados:

- `AlunoController`
- `ProfessorController`
- `DisciplinaController`
- `MatriculaAlunoController`

Eles usam anotacoes como:

- `@RestController`
- `@RequestMapping`
- `@GetMapping`
- `@PostMapping`
- `@PutMapping`
- `@PatchMapping`
- `@DeleteMapping`

## 10. Endpoints da API

### 10.1 Alunos

```text
POST /alunos
GET /alunos
GET /alunos/{id}
PUT /alunos/{id}
DELETE /alunos/{id}
GET /alunos/{id}/historico
```

### 10.2 Professores

```text
POST /professores
GET /professores
GET /professores/{id}
PUT /professores/{id}
DELETE /professores/{id}
```

### 10.3 Disciplinas

```text
POST /disciplinas
GET /disciplinas
GET /disciplinas?professorId=1
GET /disciplinas/{id}
PUT /disciplinas/{id}
DELETE /disciplinas/{id}
```

### 10.4 Matriculas

```text
POST /matriculas
GET /matriculas
GET /matriculas?disciplinaId=1
GET /matriculas/{id}
PATCH /matriculas/{id}/notas
PATCH /matriculas/{id}/trancar
```

## 11. Verbos HTTP Usados

### GET

Usado para buscar dados.

Exemplo:

```text
GET /alunos
```

### POST

Usado para criar recursos.

Exemplo:

```text
POST /alunos
```

### PUT

Usado para atualizar um recurso inteiro.

Exemplo:

```text
PUT /alunos/1
```

### PATCH

Usado para alterar parte de um recurso.

Exemplo:

```text
PATCH /matriculas/1/notas
```

### DELETE

Usado para remover um recurso.

Exemplo:

```text
DELETE /alunos/1
```

## 12. DTOs

DTO significa Data Transfer Object.

No projeto, DTOs foram usados para controlar melhor os dados enviados e recebidos pela API.

DTOs criados:

- `DisciplinaRequest`
- `MatriculaRequest`
- `NotasRequest`
- `HistoricoAlunoResponse`

### 12.1 DisciplinaRequest

Usado para criar ou atualizar disciplinas.

Contem:

- nome
- codigo
- cargaHoraria
- professorId

O motivo de usar DTO aqui e que a disciplina precisa receber apenas o ID do professor, nao o objeto professor inteiro.

### 12.2 MatriculaRequest

Usado para matricular um aluno.

Contem:

- alunoId
- disciplinaId

### 12.3 NotasRequest

Usado para lancar notas.

Contem:

- nota1
- nota2

As notas possuem validacao entre 0 e 10.

### 12.4 HistoricoAlunoResponse

Usado para devolver o historico academico do aluno.

Contem:

- matriculaId
- aluno
- disciplina
- professor
- notas
- media
- status

## 13. Validacoes

O projeto usa Bean Validation.

Exemplos:

- `@NotBlank`
- `@NotNull`
- `@Email`
- `@Positive`
- `@DecimalMin`
- `@DecimalMax`

Essas anotacoes impedem dados invalidos na API.

## 14. Tratamento de Erros

Arquivo:

```text
config/GlobalExceptionHandler.java
```

Esse arquivo centraliza os erros da API.

Ele trata:

- Erros de regra de negocio com `ResponseStatusException`.
- Erros de validacao com `MethodArgumentNotValidException`.

Isso deixa as respostas de erro mais organizadas.

## 15. Swagger

O Swagger esta configurado em:

```text
http://localhost:8080/swagger-ui.html
```

Ele permite:

- Visualizar todos os endpoints.
- Testar requisicoes.
- Ver os modelos JSON.
- Apresentar a API sem precisar usar Insomnia/Postman.

## 16. Banco de Dados

O banco usado e PostgreSQL.

Configuracao:

```text
Host: localhost
Porta: 5434
Banco: aluno_online
Usuario: postgres
Senha: postgres
```

O Hibernate cria as tabelas automaticamente por causa desta configuracao:

```properties
spring.jpa.hibernate.ddl-auto=update
```

## 17. Docker

O arquivo `docker-compose.yml` sobe um PostgreSQL para o projeto.

Comando:

```bash
docker compose up -d
```

A porta escolhida foi `5434` para evitar conflito com outros bancos que ja estavam rodando na maquina.

## 18. Dados Iniciais

O projeto tem um `DataLoader` que insere dados iniciais quando o banco esta vazio.

Ele cria:

- 3 alunos.
- 2 professores.
- 2 disciplinas.
- 3 matriculas.
- notas para algumas matriculas.

Isso facilita a demonstracao.

## 19. Como Rodar

Entre na pasta:

```bash
cd '/home/haendel/Área de Trabalho/TRABALHO_JAVA_SPRING_ALUNO_ONLINE_HAENDEL_RIBEIRO'
```

Suba o banco:

```bash
docker compose up -d
```

Rode a API:

```bash
mvn spring-boot:run
```

Acesse:

```text
http://localhost:8080/swagger-ui.html
```

## 20. Roteiro de Apresentacao

### 20.1 Abertura

Fale:

> Meu projeto e uma API REST chamada Aluno Online, feita com Java 21 e Spring Boot. Ela segue o guia da disciplina e usa arquitetura em camadas: model, repository, service, controller, DTOs e config. O sistema gerencia alunos, professores, disciplinas e matriculas.

### 20.2 Mostrar a Estrutura

Mostre os pacotes:

- model
- repository
- service
- controller
- dtos
- enums
- config

Fale:

> Cada camada tem uma responsabilidade. O controller recebe as requisicoes, o service executa as regras de negocio, o repository acessa o banco e o model representa as tabelas.

### 20.3 Mostrar Models

Mostre:

- `Aluno`
- `Professor`
- `Disciplina`
- `MatriculaAluno`

Explique o `@ManyToOne` em disciplina/professor e matricula/aluno/disciplina.

### 20.4 Mostrar Repositories

Explique:

> Os repositories herdam de JpaRepository. Com isso, o Spring Data JPA fornece metodos prontos para salvar, listar, buscar e deletar registros.

### 20.5 Mostrar Services

Explique as regras:

- CPF unico.
- Email unico.
- Codigo de disciplina unico.
- Professor precisa existir para criar disciplina.
- Aluno e disciplina precisam existir para matricular.
- Matricula duplicada nao e permitida.
- Media define aprovado ou reprovado.

### 20.6 Mostrar Controllers

Mostre os endpoints e relacione com os verbos HTTP.

### 20.7 Mostrar Swagger

Abra:

```text
http://localhost:8080/swagger-ui.html
```

Teste:

1. `GET /alunos`
2. `POST /alunos`
3. `POST /matriculas`
4. `PATCH /matriculas/{id}/notas`
5. `GET /alunos/{id}/historico`

### 20.8 Mostrar Banco no DBeaver

Mostre as tabelas criadas pelo Hibernate:

- aluno
- professor
- disciplina
- matricula_aluno

## 21. Perguntas que o Professor Pode Fazer

### O que e API REST?

Resposta:

> E uma interface de comunicacao entre sistemas usando HTTP, recursos e verbos como GET, POST, PUT, PATCH e DELETE.

### O que e Controller?

Resposta:

> E a camada que recebe as requisicoes HTTP e chama o service para executar a regra necessaria.

### O que e Service?

Resposta:

> E a camada onde ficam as regras de negocio, como validacoes, calculo de media e regras de matricula.

### O que e Repository?

Resposta:

> E a camada que acessa o banco. No Spring Data JPA, ela herda de JpaRepository e ganha metodos prontos.

### O que e Model?

Resposta:

> E a entidade JPA que representa uma tabela no banco de dados.

### Por que usar DTO?

Resposta:

> Para controlar os dados que entram e saem da API. Por exemplo, ao criar disciplina eu envio professorId em vez de enviar o objeto professor inteiro.

### O que o `@ManyToOne` faz?

Resposta:

> Ele representa um relacionamento muitos-para-um. Por exemplo, muitas disciplinas podem estar ligadas a um professor.

### Como a media e calculada?

Resposta:

> A media e calculada somando nota1 e nota2 e dividindo por 2. Se for maior ou igual a 7, o aluno fica aprovado; se for menor, fica reprovado.

### Onde entra o PostgreSQL?

Resposta:

> O PostgreSQL e o banco relacional onde os dados sao persistidos. O Spring Data JPA faz a comunicacao com ele.

### Para que serve o Swagger?

Resposta:

> Serve para documentar e testar os endpoints da API pelo navegador.

## 22. Resumo Para Decorar

> Meu projeto e uma API REST chamada Aluno Online, feita com Java 21, Spring Boot e PostgreSQL. Ela segue arquitetura em camadas com model, repository, service, controller, DTOs e config. O sistema permite cadastrar alunos, professores, disciplinas, matricular alunos, lancar notas, calcular media e gerar historico academico. Usei Spring Web para os endpoints, Spring Data JPA para o banco, Bean Validation para validar dados, Lombok para reduzir codigo repetitivo e Swagger para documentar/testar a API.

## 23. Conclusao

O projeto esta completo porque aplica os principais conteudos da disciplina:

- Backend com Java.
- Spring Boot.
- API REST.
- Verbos HTTP.
- Arquitetura em camadas.
- Banco de dados PostgreSQL.
- Spring Data JPA.
- DTOs.
- Validacoes.
- Relacionamentos.
- Swagger.

Ele reproduz o projeto Aluno Online do guia e acrescenta regras completas de matricula, notas, status, historico academico, DTOs de resposta, endpoint de resumo, Swagger descritivo e testes automatizados.

## 24. Melhorias Adicionadas

Apos a primeira versao, o projeto recebeu melhorias sem alterar a proposta original do guia:

- DTOs de resposta para alunos, professores, disciplinas e matriculas.
- Mapper centralizado em `ApiMapper`.
- Endpoint `GET /resumo` com indicadores academicos.
- Anotacoes Swagger `` e `` nos controllers.
- Testes automatizados com H2 para validar media, aprovacao, reprovacao e matricula duplicada.

Essas melhorias deixam a API mais organizada, mais segura para apresentacao e mais proxima de um projeto real em Spring Boot.
