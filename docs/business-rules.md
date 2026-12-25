# Regras de negócio
| ID | Regra | Estado |
|---|---|---|
| RN01 | Entradas booleanas 0/1; oito operadores cadastrados | Atual |
| RN02 | NOT ignora B; tabela de duas linhas, demais quatro | Atual |
| RN03 | Implicação equivale a ¬A ∨ B; equivalência a A = B | Atual |
| RN04 | Conversão de inteiros nas bases 2,8,10,16; rejeitar dígitos inválidos | Parcial |
| RN05 | Ambos motores devem aceitar a mesma gramática ASCII `[+-]?[0-9A-Fa-f]+`, validar dígitos pela base, limitar a 1024 dígitos e produzir mesma saída canônica | Proposta |
| RN06 | Falha não pode ser exibida como sucesso; execução Python tem timeout de 10 s | Atual |
| RN07 | Não executar código arbitrário do usuário; apenas operações cadastradas | Atual |
| RN08 | Simulações de laços devem ter limite de 1000 passos e trace ordenado | Proposta |
| RN09 | Histórico pertence ao usuário autenticado; cada execução tem estado e versão do motor | Proposta |
| RN10 | Estados: RUNNING → SUCCESS ou ERROR; estados terminais imutáveis; duração não negativa | Proposta |
| RN11 | Tentativa pertence a usuário e exercício; pontuação 0–100, calculada no servidor | Proposta |
| RN12 | Não registrar senhas, tokens ou entradas sensíveis em logs; política de retenção a definir | Proposta |

## Critérios de aceite (Given/When/Then)
- CA01 / RN01: dado A=1 e B=0, quando executar AND, então saída=0 e tabela com quatro combinações.
- CA02 / RN02: dado A=1, quando executar NOT com qualquer B, então saída=0 e duas linhas.
- CA03 / RN04: dado 42 em decimal, quando converter para binário, então saída=101010; dado 2 em binário, então erro.
- CA04 / RN05: dado `1_0`, ambos motores devem rejeitar; hoje Python aceita e Java rejeita. Dado `-FF` em hexadecimal, ambos retornam `-255` em decimal.
- CA05 / RN06: dado executável Python inexistente, quando executar, então apresentar falha e reabilitar botão.
- CA06 / RN08: dado laço acima de 1000 passos, interromper com erro controlado e sem travar interface.
- CA07 / RN09: dado usuário A, ao solicitar histórico de B, negar acesso.
- CA08 / RN10: dada execução SUCCESS, rejeitar transição para RUNNING.
- CA09 / RN11: rejeitar pontuação 101 e tentativa sem exercício válido.

## Regras da sprint 01
- RN13: variáveis e comparação aceitam inteiros ASCII de magnitude até 1000000.
- RN14: repetição limitada a 0–100 iterações; registrar cada atualização do acumulador na saída.
- RN15: conversão aceita até 256 dígitos ASCII válidos, sinal opcional e espaços ASCII externos; rejeita prefixos e underscores.
