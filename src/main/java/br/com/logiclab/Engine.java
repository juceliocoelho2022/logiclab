package br.com.logiclab;

public final class Engine {
    private Engine() {
    }

    public enum Op {AND, OR, NOT, XOR, NAND, NOR, IMPLIES, EQUIV}

    public static boolean calculate(boolean a, boolean b, Op op) {
        return switch (op) {
            case AND -> a && b;
            case OR -> a || b;
            case NOT -> !a;
            case XOR -> a ^ b;
            case NAND -> !(a && b);
            case NOR -> !(a || b);
            case IMPLIES -> !a || b;
            case EQUIV -> a == b;
        };
    }

    public static String convert(String value, int from, int to) {
        if (!validBase(from) || !validBase(to)) throw new IllegalArgumentException("Base inválida");
        return new java.math.BigInteger(value.strip(), from).toString(to).toUpperCase(java.util.Locale.ROOT);
    }

    private static boolean validBase(int base) {
        return base == 2 || base == 8 || base == 10 || base == 16;
    }
}
