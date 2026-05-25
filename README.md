# Aluno Online - API REST com Spring Boot

Projeto da disciplina de Tecnologias para Back-end I. A aplicacao implementa uma API REST para gerenciamento academico simples, com cadastro de alunos, professores, disciplinas e matriculas.

## Tecnologias Utilizadas

- Java 21
- Spring Boot 3.3.5
- Maven
- Spring Web
- Spring Data JPA
- Bean Validation
- PostgreSQL
- H2 para testes automatizados
- Lombok
- Swagger/OpenAPI
- Docker Compose

## Objetivo do Projeto

O objetivo do sistema e controlar dados academicos basicos:

- Cadastrar, listar, buscar, atualizar e remover alunos.
- Cadastrar, listar, buscar, atualizar e remover professores.
- Cadastrar, listar, buscar, atualizar e remover disciplinas vinculadas a professores.
- Matricular alunos em disciplinas.
- Lancar notas.
- Calcular media.
- Atualizar status da matricula.
- Gerar historico academico do aluno.

## Arquitetura Utilizada

O projeto usa arquitetura em camadas:

```text
Controller -> Service -> Repository -> Model -> Banco de Dados
```

### Controller

Recebe as requisicoes HTTP, valida os dados de entrada e retorna respostas REST. Os controllers ficam em:

```text
src/main/java/br/com/alunoonline/api/controller
```

### Service

Concentra as regras de negocio, como validacao de dados duplicados, busca por ID, matricula de aluno, lancamento de notas e calculo de media. Os services ficam em:

```text
src/main/java/br/com/alunoonline/api/service
```

### Repository

Faz a comunicacao com o banco de dados usando Spring Data JPA. Os repositories estendem `JpaRepository` e ficam em:

```text
src/main/java/br/com/alunoonline/api/repository
```

### Model

Representa as entidades JPA que viram tabelas no banco. As entidades ficam em:

```text
src/main/java/br/com/alunoonline/api/model
```

### DTOs

Organizam os dados de entrada e saida da API. O projeto usa DTOs para evitar retorno direto de entidades JPA em respostas mais completas. Os DTOs ficam em:

```text
src/main/java/br/com/alunoonline/api/dtos
```

### Config

Contem configuracoes gerais, tratamento global de erros, configuracao do Swagger e carregamento inicial de dados. Os arquivos ficam em:

```text
src/main/java/br/com/alunoonline/api/config
```

## Estrutura do Projeto

```text
src/main/java/br/com/alunoonline/api/
|-- config
|-- controller
|-- dtos
|-- enums
|-- model
|-- repository
`-- service
```

## Detalhamento do Codigo

### Aluno

A entidade `Aluno` representa a tabela `aluno`.

Campos principais:

- `id`
- `nome`
- `cpf`
- `email`

Regras aplicadas:

- Nome obrigatorio.
- CPF obrigatorio e unico.
- Email obrigatorio, valido e unico.

Endpoints:

- `POST /alunos`
- `GET /alunos`
- `GET /alunos/{id}`
- `PUT /alunos/{id}`
- `DELETE /alunos/{id}`
- `GET /alunos/{id}/historico`

### Professor

A entidade `Professor` representa a tabela `professor`.

Campos principais:

- `id`
- `nome`
- `email`
- `especialidade`

Regras aplicadas:

- Nome obrigatorio.
- Email obrigatorio, valido e unico.
- Especialidade obrigatoria.

Endpoints:

- `POST /professores`
- `GET /professores`
- `GET /professores/{id}`
- `PUT /professores/{id}`
- `DELETE /professores/{id}`

### Disciplina

A entidade `Disciplina` representa a tabela `disciplina` e possui relacionamento `@ManyToOne` com `Professor`.

Campos principais:

- `id`
- `nome`
- `codigo`
- `cargaHoraria`
- `professor`

Endpoints:

- `POST /disciplinas`
- `GET /disciplinas`
- `GET /disciplinas?professorId=1`
- `GET /disciplinas/{id}`
- `PUT /disciplinas/{id}`
- `DELETE /disciplinas/{id}`

### MatriculaAluno

A entidade `MatriculaAluno` representa a matricula de um aluno em uma disciplina. Ela possui relacionamento `@ManyToOne` com `Aluno` e `Disciplina`.

Campos principais:

- `id`
- `aluno`
- `disciplina`
- `nota1`
- `nota2`
- `media`
- `status`
- `dataMatricula`

Endpoints:

- `POST /matriculas`
- `GET /matriculas`
- `GET /matriculas?disciplinaId=1`
- `GET /matriculas/{id}`
- `PATCH /matriculas/{id}/notas`
- `PATCH /matriculas/{id}/trancar`

## Regra de Aprovacao

A media e calculada assim:

```text
media = (nota1 + nota2) / 2
```

Status possiveis:

- `MATRICULADO`: matricula criada sem notas.
- `APROVADO`: media maior ou igual a 7.
- `REPROVADO`: media menor que 7.
- `TRANCADO`: matricula trancada.

## Como Rodar o Projeto

Entre na pasta do projeto:

```bash
cd 'TRABALHO_JAVA_SPRING_ALUNO_ONLINE_HAENDEL_RIBEIRO'
```

Suba o PostgreSQL:

```bash
docker compose up -d
```

Rode a API:

```bash
mvn spring-boot:run
```

A API ficara disponivel em:

```text
http://localhost:8080
```

Swagger:

```text
http://localhost:8080/swagger-ui.html
```

## Banco de Dados no DBeaver

Configuracao da conexao:

```text
Host: localhost
Porta: 5434
Banco: aluno_online
Usuario: postgres
Senha: postgres
```

O projeto carrega dados iniciais automaticamente pela classe `DataLoader`, incluindo registros nas tabelas `aluno`, `professor`, `disciplina` e `matricula_aluno`.

## Exemplos de JSON

### Criar aluno

```json
{
  "nome": "Carlos Lima",
  "cpf": "12345678901",
  "email": "carlos@email.com"
}
```

### Criar professor

```json
{
  "nome": "Kelson Almeida",
  "email": "kelson@programaai.dev",
  "especialidade": "Backend Java/Spring"
}
```

### Criar disciplina

```json
{
  "nome": "Tecnologias para Back-end I",
  "codigo": "BACK1",
  "cargaHoraria": 60,
  "professorId": 1
}
```

### Matricular aluno

```json
{
  "alunoId": 1,
  "disciplinaId": 1
}
```

### Lancar notas

```json
{
  "nota1": 8.0,
  "nota2": 9.0
}
```

## Colecao do Insomnia

Uma colecao pronta para importar no Insomnia esta em:

```text
docs/insomnia/aluno-online-insomnia.json
```

## Prints das Requisicoes no Insomnia

Os prints das requisicoes feitas no Insomnia devem ficar nesta pasta:

```text
docs/prints/insomnia
```

### Alunos

![POST aluno](docs/prints/insomnia/01-post-aluno.png)
![GET alunos](docs/prints/insomnia/02-get-alunos.png)
![GET aluno por id](docs/prints/insomnia/03-get-aluno-id.png)
![PUT aluno](docs/prints/insomnia/04-put-aluno.png)
![DELETE aluno](docs/prints/insomnia/05-delete-aluno.png)

### Professores

![POST professor](docs/prints/insomnia/06-post-professor.png)
![GET professores](docs/prints/insomnia/07-get-professores.png)
![PUT professor](docs/prints/insomnia/08-put-professor.png)
![DELETE professor](docs/prints/insomnia/09-delete-professor.png)

### Disciplinas e Matriculas

![POST disciplina](docs/prints/insomnia/10-post-disciplina.png)
![GET disciplinas](docs/prints/insomnia/11-get-disciplinas.png)
![POST matricula](docs/prints/insomnia/12-post-matricula.png)
![PATCH notas](docs/prints/insomnia/13-patch-notas.png)
![GET historico](docs/prints/insomnia/14-get-historico.png)

## Prints do DBeaver

Os prints do DBeaver devem ficar nesta pasta:

```text
docs/prints/dbeaver
```

![Tabela aluno no DBeaver](docs/prints/dbeaver/01-tabela-aluno.png)
![Tabela professor no DBeaver](docs/prints/dbeaver/02-tabela-professor.png)

## Testes Automatizados

O projeto possui testes automatizados com H2 para validar regras de matricula.

Execute:

```bash
mvn test
```

Resultado esperado:

```text
BUILD SUCCESS
```
