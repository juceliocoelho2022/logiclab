# Estratégia de qualidade
| Nível | Ferramenta | Estado |
|---|---|---|
| Unidade Java | EngineCheck | Atual |
| Unidade Python | unittest | Atual |
| Contrato | fixtures comuns Java/Python | Planejado |
| Integração | PostgreSQL real em Testcontainers | Planejado |
| UI | smoke manual, automação futura | Manual |
| Segurança | análise de dependências e segredos | Planejado |

Executar `./test.ps1`. Casos mínimos: todos operadores e combinações, bases inválidas, números negativos, zero, entrada vazia, caracteres inválidos, timeout e executável inexistente. Para contrato, comparar valores normalizados e códigos de erro, não mensagens de console. Para banco, validar migration em instância descartável, FKs, CHECKs, índices e isolamento de usuários. Não declarar cobertura sem relatório.
