# Modelo de dados — PostgreSQL (proposto, não integrado)

Um banco relacional inicialmente. Java e Python são motores, não bancos distintos. A futura camada de aplicação será responsável por persistir e autorizar acessos.

```mermaid
erDiagram
 APP_USER ||--o{ SIMULATION_RUN : executa
 LABORATORY ||--o{ SIMULATION_RUN : classifica
 ENGINE_VERSION ||--o{ SIMULATION_RUN : processa
 SIMULATION_RUN ||--o{ RUN_STEP : detalha
 LABORATORY ||--o{ EXERCISE : contem
 APP_USER ||--o{ ATTEMPT : realiza
 EXERCISE ||--o{ ATTEMPT : avalia
 APP_USER {
 bigint id PK
 text email UK
 text password_hash
 text role
 timestamptz created_at
 }
 LABORATORY {
 bigint id PK
 text code UK
 text title
 }
 ENGINE_VERSION {
 bigint id PK
 text language
 text version
 }
 SIMULATION_RUN {
 bigint id PK
 bigint user_id FK
 bigint laboratory_id FK
 bigint engine_version_id FK
 jsonb input_data
 jsonb output_data
 text status
 text error_code
 timestamptz started_at
 timestamptz finished_at
 bigint duration_ms
 }
 RUN_STEP {
 bigint run_id PK,FK
 integer step_no PK
 jsonb state
 }
 EXERCISE {
 bigint id PK
 bigint laboratory_id FK
 text statement
 jsonb expected_result
 }
 ATTEMPT {
 bigint id PK
 bigint user_id FK
 bigint exercise_id FK
 jsonb answer
 numeric score
 timestamptz created_at
 }
```

## Dicionário e decisões
| Entidade | Finalidade | Integridade |
|---|---|---|
| app_user | Identidade e papel | e-mail único normalizado; hash, nunca senha em texto |
| laboratory | Catálogo de laboratórios | código único |
| engine_version | Identificação reprodutível do motor | linguagem + versão únicos |
| simulation_run | Histórico de execução | FKs obrigatórias, estado e datas coerentes |
| run_step | Trace ordenado | PK composta por execução e número do passo |
| exercise | Enunciado e resposta esperada | laboratório obrigatório; resposta não exposta ao estudante |
| attempt | Resposta e nota | usuário/exercício obrigatórios; nota 0–100 |

JSONB guarda entradas e saídas heterogêneas; identificadores, estados e relacionamentos são normalizados. Índices para histórico por usuário e tentativas por exercício. O DDL restringe exclusões de entidades referenciadas; política de anonimização e retenção deve ser definida antes de produção. Transições imutáveis e autorização exigem implementação adicional na aplicação. Sem dados reais ou credenciais.
