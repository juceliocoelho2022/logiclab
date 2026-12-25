# Sprint 02 — Engineering Quality

## Critérios de aceite
- JUnit parametrizado para tabelas-verdade, conversões, condições e limites.
- JaCoCo: 90% linhas e 85% branches dos motores Engine e Programming.
- Python e 21 contratos preservados.
- CI em Windows e Linux; relatório publicado como artefato.

## Exercício do desenvolvedor
Execute `mvn clean verify`, abra `target/site/jacoco/index.html`, identifique branches não cobertos e escreva um teste antes de alterar a implementação. Execute `mvn -Pstatic-analysis verify` separadamente e analise os achados. Não reduza metas apenas para passar o pipeline.

## Limitações
Maven e dependências não disponíveis no ambiente de preparação; execução JUnit, JaCoCo e análise estática pendentes. Banco e DER continuam planejados.
