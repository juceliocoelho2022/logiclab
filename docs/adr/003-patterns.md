# ADR 003 — Extensão incremental dos laboratórios

Status: implementado, aguardando homologação.

Strategy: SimulationEngine; Simple Factory: EngineFactory; Command: SimulationCommand; Registry: LaboratoryRegistry; Adapter: JavaEngine e PythonEngine. A fábrica simples não é o Factory Method GoF. O registro centraliza metadados e aridade; novos laboratórios ainda exigem implementação nos motores e na UI. Evitamos reflexão e frameworks nesta etapa.
