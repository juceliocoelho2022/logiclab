# LogicLab | Computational Logic Simulator

![Java](https://img.shields.io/badge/Java-21-orange) ![Python](https://img.shields.io/badge/Python-3.10%2B-blue) ![Version](https://img.shields.io/badge/version-0.4.1-blue) ![Status](https://img.shields.io/badge/status-development-yellow)

Laboratório educacional para experimentar fundamentos da computação, comparar implementações Java e Python e aprender engenharia de software por meio de entregas incrementais.

## Visão e escopo
Estudantes, docentes e desenvolvedores podem configurar entradas e observar resultados reproduzíveis. A versão atual é desktop, sem autenticação, persistência ou execução de código arbitrário. A plataforma web e o banco PostgreSQL são propostas futuras.

## Recursos atuais
- Oito operadores: AND, OR, NOT, XOR, NAND, NOR, IMPLIES, EQUIV.
- Tabelas-verdade e conversões inteiras entre bases 2, 8, 10 e 16.
- Seleção Java/Python, três temas, navegação lateral e execução assíncrona.

- Variáveis (soma e produto), condicionais (comparação) e repetições (acumulador com rastreamento).
- Contrato de conversão ASCII, até 256 dígitos; testes cruzados Java/Python.

## Arquitetura atual
```mermaid
flowchart LR
 U[Usuário] --> UI[Java Swing]
 UI --> S[SimulationService]
 S --> PORT[SimulationEngine]
 J[JavaEngine] -. implementa .-> PORT
 P[PythonEngine] -. implementa .-> PORT
 J --> D[Engine e Programming]
 P --> PY[Motor Python CLI]
```

## Executar localmente
Requisitos: JDK 21, Python 3.10+ no PATH, IntelliJ IDEA ou terminal; Maven 3.9+ no PATH para testes e empacotamento.
Abra a pasta raiz no IntelliJ, selecione JDK 21, importe o pom.xml e execute `br.com.logiclab.Main` com diretório de trabalho na raiz.
```powershell
.\run.ps1
.\test.ps1
python -m unittest discover -s python -v
```
JUnit 5 e Surefire executam testes parametrizados. `mvn clean verify` gera o relatório `target/site/jacoco/index.html` e exige 90% de linhas e 85% de branches nos motores (não na interface). `mvn -Pstatic-analysis verify` ativa Checkstyle e SpotBugs, agora obrigatório no script e CI. O script também executa Python e os contratos.

## Documentação de engenharia
- [Visão, personas e backlog](docs/product.md)
- [Regras de negócio e critérios de aceite](docs/business-rules.md)
- [Arquitetura e riscos](docs/architecture.md)
- [DER e dicionário de dados](docs/database-model.md)
- [DDL PostgreSQL proposto](database/V001__initial_schema.sql)
- [Estratégia de testes](docs/testing.md)
- [ADR 001 — persistência](docs/adr/001-persistence.md)
- [Contribuição e Definition of Done](CONTRIBUTING.md)
- [Segurança](SECURITY.md)
- [Histórico](CHANGELOG.md)

## Qualidade
- [Sprint 02 — Engineering Quality](docs/sprint-02.md)

## Roadmap
| Versão | Objetivo | Estado |
|---|---|---|
| 0.2.0 | Desktop e motores | Implementado |
| 0.3.0 | Condições, laços e contrato comum | Implementado |
| 0.4.1 | Busca e ordenação | Planejado |
| 0.5.0 | Persistência e histórico | Planejado |
| 0.6.0 | API e frontend web | Planejado |
| 1.0.0 | Segurança, acessibilidade e operação | Planejado |

## Autor
Jucelio Farias Coelho. Licença ainda não definida; publicação pública não implica autorização de reutilização.

- [ADR 002 — separação dos motores](docs/adr/002-engine-port.md)

## v0.4.1 — Design Patterns

Strategy, Simple Factory, Command, Registry e Adapter. Consulte [ADR 003](docs/adr/003-patterns.md).

## Algorithm Visualizer
Cinco novos laboratórios: Bubble, Selection, Insertion, busca linear e binária. Vetores de 1 a 30 inteiros entre -999 e 999. Controle manual de etapas, barras textuais, contadores e rastreamento. Busca binária exige ordem crescente; índice começa em zero, -1 indica ausência. Comparações de busca contam posições visitadas, sem incluir validação da ordenação.

## v0.4.1 — Advanced Algorithms & Animation

12 laboratórios; Merge Sort e Quick Sort em Java e Python, gráfico Swing, reprodução, pausa, velocidade e vetores aleatórios. Consulte [Sprint 05](docs/sprint-05.md).
