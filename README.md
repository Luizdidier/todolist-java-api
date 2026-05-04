# Todolist API

API REST para autenticacao de usuarios e gerenciamento de tarefas, com JWT, regras de negocio de fluxo de status e persistencia local com H2.

## O que o projeto faz

- autentica usuario via email/senha e retorna token JWT;
- disponibiliza endpoint para obter perfil do usuario logado;
- permite criar, atualizar, alterar status, atribuir e listar tarefas;
- aplica regras de dominio para ownership e transicoes de status.

## Stack

- Java 21
- Spring Boot 4.0.6
- Spring Web MVC
- Spring Data JPA
- Spring Security (OAuth2 Resource Server JWT)
- H2 Database
- Maven

## Pre-requisitos

- JDK 21 instalado
- Maven (ou usar o Maven Wrapper do projeto)

## Como rodar localmente

Na raiz do projeto:

```bash
./mvnw spring-boot:run
```

No Windows (PowerShell/CMD), pode usar:

```bash
mvnw.cmd spring-boot:run
```

Aplicacao sobe por padrao em:
- `http://localhost:8080`

## Banco de dados

- URL configurada: `jdbc:h2:file:./data/todolistdb`
- Console H2 habilitado em: `http://localhost:8080/h2-console`
- Usuario: `sa`
- Senha: vazia
- Schema: `spring.jpa.hibernate.ddl-auto=update`

O projeto tambem possui seed automatico de usuario admin (se nao existir):
- email: `admin@admin.com`
- senha: `123456`

## Fluxo rapido de teste da API

1. `POST /api/authenticate`
2. `GET /api/auth/me`
3. `POST /api/tasks`
4. `GET /api/tasks/me`

Colecao Postman incluida no repositorio:
- `todolist.postman_collection.json`

## Endpoints principais

### Auth

- `POST /api/authenticate`
- `GET /api/auth/me`

### Tasks

- `POST /api/tasks`
- `PUT /api/tasks/{taskId}`
- `PATCH /api/tasks/{taskId}/status`
- `PATCH /api/tasks/{taskId}/assign`
- `GET /api/tasks/me`

## Comandos uteis

Compilar:

```bash
./mvnw -DskipTests compile
```

Rodar testes:

```bash
./mvnw test
```

Build:

```bash
./mvnw clean package
```

## Documentacao complementar

- Especificacao funcional/tecnica: `SPEC.md`
- Guia de atuacao para agentes: `AGENTS.md`
