# Product brief e backlog

## Personas e resultados
Estudante: compreender o resultado, não apenas copiá-lo. Professor: demonstrar exemplos reproduzíveis. Desenvolvedor: comparar semântica e testar algoritmos.
Métrica proposta: taxa de simulações válidas concluídas, taxa de divergência entre motores, exercícios concluídos. Baseline ainda inexistente; não coletar dados pessoais sem finalidade definida.

## Backlog priorizado
| ID | História | Prioridade | Aceite | Estimativa inicial |
|---|---|---|---|---|
| US01 | Como estudante, quero entradas lógicas e tabela-verdade | P0 | RN01–03 | 3 |
| US02 | Como estudante, quero converter bases | P0 | RN04 | 3 |
| US03 | Como dev, quero resultados equivalentes entre motores | P0 | RN05 | 5 |
| US04 | Como estudante, quero simular IF e laços | P0 | RN08 | 5 |
| US05 | Como estudante, quero visualizar cada passo | P1 | RN08 | 5 |
| US06 | Como usuário, quero consultar meu histórico | P1 | RN09–10 | 5 |
| US07 | Como professor, quero exercícios e tentativas | P2 | RN11 | 8 |
| US08 | Como operador, quero métricas sem dados sensíveis | P2 | RN12 | 5 |

Estimativas em story points, sujeitas a refinamento. US01/02 existem parcialmente; US03–08 não estão concluídas.

## Sprint 1 — proposta
Objetivo: contrato determinístico Java/Python e laboratório IF. Criar testes de caracterização, normalizar entradas, implementar condição simples com trace e revisar UX. Demonstração: executar os mesmos casos nos dois motores. Não iniciar banco antes do aceite do contrato.
