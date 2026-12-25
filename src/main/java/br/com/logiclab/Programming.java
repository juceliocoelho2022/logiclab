package br.com.logiclab;

/**
 * Pure, bounded simulations; no arbitrary code execution.
 */
public final class Programming {
    private Programming() {
    }

    private static int parse(String raw) {
        if (!raw.matches("[+-]?[0-9]{1,7}")) throw new IllegalArgumentException("Inteiro inválido");
        int n = Integer.parseInt(raw);
        if (Math.abs(n) > 1000000) throw new IllegalArgumentException("Limite: 1000000");
        return n;
    }

    public static String simulate(String mode, String first, String second) {
        int a = parse(first);
        return switch (mode) {
            case "variables" -> {
                int b = parse(second);
                yield "a = " + a + "\nb = " + b + "\nsoma = " + (a + b) + "\nproduto = " + ((long) a * b);
            }
            case "condition" -> {
                int b = parse(second);
                yield "a = " + a + "\nb = " + b + "\na > b: " + (a > b) + "\nResultado: " + (a > b ? "A maior" : a == b ? "Iguais" : "B maior");
            }
            case "loop" -> {
                if (a < 0 || a > 100) throw new IllegalArgumentException("Limite: 0 a 100");
                StringBuilder trace = new StringBuilder("soma = 0");
                int sum = 0;
                for (int i = 1; i <= a; i++) {
                    sum += i;
                    trace.append("\ni = ").append(i).append("; soma = ").append(sum);
                }
                yield trace.append("\nResultado: ").append(sum).toString();
            }
            default -> throw new IllegalArgumentException("Modo inválido");
        };
    }
}
