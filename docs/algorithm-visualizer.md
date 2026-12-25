# Algorithm Visualizer

RN16: vetor de 1 a 30 inteiros entre -999 e 999.

RN17: busca binária exige vetor ordenado; resultado é um índice válido ou -1.

RN18: contadores de busca medem posições visitadas; validação prévia não entra no contador.

| Algoritmo | Melhor | Médio | Pior |
|---|---|---|---|
| Bubble otimizado | O(n) | O(n²) | O(n²) |
| Selection | O(n²) | O(n²) | O(n²) |
| Insertion | O(n) | O(n²) | O(n²) |
| Linear | O(1) | O(n) | O(n) |
| Binary | O(1) | O(log n) | O(log n) |

A validação de ordenação custa O(n); armazenar snapshots aumenta o custo de memória.
