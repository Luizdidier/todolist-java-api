# AGENTS Guide

## Missao

Ajudar na evolucao do projeto de forma segura, mantendo consistencia arquitetural, regras de negocio e contratos da API.

## Contexto Tecnico Rapido

- Stack: Spring Boot, Spring Web MVC, Spring Data JPA, Spring Security JWT, H2, Maven.
- Arquitetura: separacao em `domain`, `application`, `infrastructure`, `presentation`.
- API principal: autenticacao (`/api/authenticate`, `/api/auth/me`) e tarefas (`/api/tasks/*`).

## Regras de Intervencao

1. Preservar responsabilidades por camada:
   - regra de negocio em `domain`;
   - orquestracao em `application/usecase`;
   - detalhes de framework em `infrastructure`;
   - HTTP e contrato externo em `presentation`.
2. Nao quebrar contratos publicos existentes sem alinhamento explicito.
3. Manter tratamento de erros padronizado via `GlobalExceptionHandler`.
4. Evitar alteracoes destrutivas de dados/esquema sem solicitacao explicita.
5. Em mudancas de seguranca, manter comportamento stateless com JWT.

## Convencoes de Codigo

- DTOs em `application/dto/...` (request/response separados por contexto).
- Casos de uso com nome em verbo + objetivo (`CreateTaskUseCase`, `AssignTaskUseCase`).
- Repositorios de dominio como portas (`domain/repository`), com adapters em `infrastructure/persistence/adapter`.
- Evitar logica de negocio em controller.
- Validacoes de payload com Bean Validation (`jakarta.validation`) sempre que aplicavel.

## Playbook: Adicionar Endpoint

1. Definir DTO de request/response em `application/dto`.
2. Implementar/ajustar caso de uso em `application/usecase`.
3. Expor endpoint em `presentation/controller`.
4. Garantir mapeamento de erros adequado em `presentation/exception`.
5. Revisar impacto de seguranca em `infrastructure/config/SecurityConfig`.
6. Atualizar `todolist.postman_collection.json` quando o endpoint for relevante para teste manual.

## Playbook: Alterar Regra de Task

1. Alterar regra no modelo de dominio (`domain/model/Task`).
2. Adaptar use cases que dependem da regra.
3. Validar retornos/erros esperados para endpoints afetados.
4. Revisar mapeamentos em `TaskResponseMapper` e DTOs de task.

## Playbook: Ajustar Persistencia JPA

1. Revisar entidades em `infrastructure/persistence/entity`.
2. Ajustar mappers em `infrastructure/persistence/mapper`.
3. Ajustar adapters/repositories JPA se necessario.
4. Verificar efeitos em cascades, relacionamentos e identidade de entidades.
5. Compilar e validar fluxo CRUD principal.

## Checklist Antes de Concluir Mudanca

- Compila sem erros (`./mvnw -DskipTests compile`).
- Endpoints principais continuam funcionais:
  - `POST /api/authenticate`
  - `GET /api/auth/me`
  - fluxo base de `POST /api/tasks` e `GET /api/tasks/me`
- Erros continuam no formato `ApiError`.
- Nao houve regressao obvia de seguranca.
- Documentacao e Postman atualizados quando aplicavel.

## Boas Praticas de Seguranca

- Nao expor credenciais em codigo novo.
- Evitar ampliar rotas `permitAll` sem justificativa.
- Tratar dados sensiveis com minimo de exposicao em respostas.
- Considerar que chaves JWT em `resources/keys` sao apenas para ambiente de estudo.

## Fora de Escopo sem Alinhamento

- Troca de banco H2 para banco de producao.
- Mudancas de estrategia de autenticacao (ex.: JWT para session).
- Refatoracoes estruturais amplas entre camadas.
