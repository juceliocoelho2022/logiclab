# Arquitetura
Atual: Swing Main controla a UI e chama Engine Java ou CLI Python via ProcessBuilder. SwingWorker evita bloquear a EDT. Python possui timeout de 10 segundos e saída capturada em arquivo temporário. Não há HTTP, banco ou autenticação.

Alvo: frontend → API modular → adaptadores de motores → persistência PostgreSQL. Um contrato versionado de entrada/saída deve preceder a migração. Evitar microsserviços prematuros.

## Riscos e dívida técnica
- Gramáticas de conversão diferentes (Python aceita underscores, Java não).
- Saídas textuais diferentes entre motores; definir DTO/JSON e testes de contrato.
- UI concentra responsabilidades; extrair serviço de execução e adaptadores.
- Testes Java manuais não são descobertos automaticamente pelo Surefire; migrar para JUnit.
- Processo Python depende de diretório de trabalho e executável configurado; validar configuração e limitar recursos antes de expor remotamente.
- Não existe teste automatizado de UI ou medição de cobertura.
