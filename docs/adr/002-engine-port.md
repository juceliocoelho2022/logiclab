# ADR 002 — Porta de simulação

Decisão: manter Engine e Programming como núcleo puro; extrair SimulationEngine e SimulationService para aplicação, adaptadores Java e Python para infraestrutura. Main é a composição e apresentação. Sem frameworks. Main final impede subclasses e trata CT_CONSTRUCTOR_THROW sem supressão. Contratos e análise estática devem passar antes da release.
