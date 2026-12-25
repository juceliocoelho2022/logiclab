# Arquitetura e regras
Swing Main coleta entradas e executa em SwingWorker. Engine é um motor Java puro. O adaptador Python chama um script fixo por ProcessBuilder, sem shell, com limite de 10 segundos. O diretório de trabalho deve ser a raiz. Não há execução de código arbitrário.

Regras: entradas lógicas booleanas; NOT ignora B; bases aceitas 2, 8, 10, 16; entradas inválidas geram erro. Não existe persistência na v0.1.0. Futuro modelo: laboratório, execução, exercício e tentativa.
