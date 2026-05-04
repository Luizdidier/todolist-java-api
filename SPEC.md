# Todolist API Specification

## 1. Visao Geral

Este projeto implementa uma API de gerenciamento de tarefas com autenticacao JWT, organizada em camadas inspiradas em Clean Architecture e DDD tatico.

Objetivos principais:
- autenticar usuarios e emitir token JWT;
- permitir criacao e gestao de tarefas com status e atribuicao;
- manter regras de negocio no dominio;
- expor endpoints HTTP consistentes e padronizar erros.

## 2. Stack Tecnica

- Java 21
- Spring Boot 4.0.6
- Spring Web MVC
- Spring Data JPA
- Spring Security + OAuth2 Resource Server (JWT)
- H2 Database
- Maven

## 3. Arquitetura

### 3.1 Camadas

- `domain`: regras de negocio, modelos e contratos de repositorio.
- `application`: casos de uso, DTOs e portas tecnicas.
- `infrastructure`: adaptadores de persistencia, seguranca e configuracao.
- `presentation`: controllers REST, mapeamentos de resposta e tratamento global de erros.

### 3.2 Fluxo de Dependencia

```mermaid
flowchart LR
  Client[ClientOrPostman] --> Presentation[PresentationControllers]
  Presentation --> Application[ApplicationUseCases]
  Application --> Domain[DomainRulesAndModels]
  Application --> Ports[RepositoryAndServicePorts]
  Infrastructure[InfrastructureAdapters] --> Ports
  Infrastructure --> Database[H2FileDatabase]
  Infrastructure --> JwtKeys[RSAPemKeys]
```

## 4. Dominio

### 4.1 Entidades e Value Concepts

- `Task`
  - campos principais: `id`, `title`, `description`, `status`, `deadline`, `ownerId`, `assigneeId`, `late`.
  - regras:
    - titulo obrigatorio;
    - `deadline` nao pode estar no passado na criacao/atualizacao;
    - somente owner pode modificar/atribuir;
    - transicoes de status permitidas:
      - `PENDING -> IN_PROGRESS`
      - `IN_PROGRESS -> DONE`
- `TaskHistory`
  - historico de mudancas de status.
- `Tag`
  - nome normalizado para lowercase/trim.
- `User`
  - dados de autenticacao e identificacao.

### 4.2 Enumeracoes

- `TaskStatus`: `PENDING`, `IN_PROGRESS`, `DONE`.

### 4.3 Excecoes de Dominio

- `BusinessException`
- `ForbiddenOperationException`
- `InvalidTaskTransitionException`
- `NotFoundException`
- `UnauthorizedOperationException`

## 5. Casos de Uso

Principais casos de uso da aplicacao:

- `AuthenticateUserUseCase`
- `GetCurrentUserProfileUseCase`
- `CreateTaskUseCase`
- `UpdateTaskUseCase`
- `UpdateTaskStatusUseCase`
- `AssignTaskUseCase`
- `ListTasksByUserUseCase`

## 6. Especificacao da API

Base URL local: `http://localhost:8080`

### 6.1 Autenticacao

#### `POST /api/authenticate`

- Auth: publica
- Request: `LoginRequest`
  - `email` (obrigatorio, formato email)
  - `password` (obrigatorio)
- Response: `AuthResponse`
  - `token`
  - `tokenType` (`Bearer`)
- Status esperados: `200`, `400`, `401`, `500`

#### `GET /api/auth/me`

- Auth: Bearer JWT obrigatorio
- Request: sem body
- Response: `UserProfileResponse`
  - `id`
  - `name`
  - `email`
- Status esperados: `200`, `401`, `404`, `500`

### 6.2 Tarefas

#### `POST /api/tasks`

- Auth: Bearer JWT obrigatorio
- Request: `CreateTaskRequest`
  - `title` (obrigatorio)
  - `description` (opcional)
  - `deadline` (opcional, `Instant`)
  - `assigneeId` (opcional, UUID)
  - `tags` (opcional, max 20)
- Response: `TaskResponse`
- Status esperados: `200`, `400`, `401`, `404`, `500`

#### `PUT /api/tasks/{taskId}`

- Auth: Bearer JWT obrigatorio
- Request: `UpdateTaskRequest`
  - `title` (obrigatorio)
  - `description` (opcional)
  - `deadline` (opcional)
  - `tags` (opcional)
- Response: `TaskResponse`
- Status esperados: `200`, `400`, `401`, `403`, `404`, `500`

#### `PATCH /api/tasks/{taskId}/status`

- Auth: Bearer JWT obrigatorio
- Request: `UpdateTaskStatusRequest`
  - `status` (`PENDING`, `IN_PROGRESS`, `DONE`)
- Response: `TaskResponse`
- Status esperados: `200`, `400`, `401`, `403`, `404`, `500`

#### `PATCH /api/tasks/{taskId}/assign`

- Auth: Bearer JWT obrigatorio
- Request: `AssignTaskRequest`
  - `assigneeId` (UUID obrigatorio)
- Response: `TaskResponse`
- Status esperados: `200`, `400`, `401`, `403`, `404`, `500`

#### `GET /api/tasks/me`

- Auth: Bearer JWT obrigatorio
- Request: sem body
- Response: lista de `TaskResponse`
- Status esperados: `200`, `401`, `404`, `500`

## 7. Seguranca

- Estrategia stateless com JWT.
- Rota publica: `/api/authenticate` e endpoints de console H2.
- Demais rotas exigem autenticacao.
- Token assinado com chave RSA privada e validado com chave RSA publica.
- Subject do token (`sub`) representa o email do usuario autenticado.

## 8. Contrato de Erros

Formato padrao (`ApiError`):
- `timestamp`
- `status`
- `error`
- `message`
- `path`

Mapeamento principal do `GlobalExceptionHandler`:
- `NotFoundException` -> `404`
- `BusinessException` -> `400`
- `ForbiddenOperationException` -> `403`
- `UnauthorizedOperationException` / `AuthenticationException` -> `401`
- `MethodArgumentNotValidException` -> `400`
- `Exception` generica -> `500` com `Unexpected error`

## 9. Persistencia e Dados

- Banco: H2 em arquivo local
  - `spring.datasource.url=jdbc:h2:file:./data/todolistdb`
- Estrategia de schema:
  - `spring.jpa.hibernate.ddl-auto=update`
- Seeder:
  - cria usuario padrao `admin@admin.com` (se nao existir) via `CommandLineRunner`.

## 10. Execucao e Operacao Local

Comandos usuais:
- executar: `./mvnw spring-boot:run`
- compilar: `./mvnw -DskipTests compile`
- testar: `./mvnw test`
- empacotar: `./mvnw clean package`

Recursos auxiliares:
- H2 Console: `/h2-console`
- Colecao Postman: `todolist.postman_collection.json`

## 11. Riscos e Melhorias Recomendadas

- chave privada JWT versionada no repositorio (nao recomendado fora de ambiente de estudo);
- usuario seed com credenciais conhecidas;
- baixa cobertura de testes automatizados de comportamento;
- `ddl-auto=update` pode gerar drift em ambientes compartilhados;
- evolucao futura recomendada: migracoes com Flyway/Liquibase e testes de integracao para fluxos de auth e task.
