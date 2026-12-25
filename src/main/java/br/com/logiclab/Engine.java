package br.com.logiclab;

public final class Engine {
    private Engine() {}
    public enum Op { AND, OR, NOT, XOR, NAND, NOR, IMPLIES, EQUIV }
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
        String normalized = value.replaceAll("^[ \t\r\n]+|[ \t\r\n]+$", "");
        String digits = switch(from) { case 2 -> "[01]"; case 8 -> "[0-7]"; case 10 -> "[0-9]"; default -> "[0-9A-Fa-f]"; };
        if (!normalized.matches("[+-]?" + digits + "{1,256}")) throw new NumberFormatException("Valor inválido");
        return new java.math.BigInteger(normalized, from).toString(to).toUpperCase(java.util.Locale.ROOT);
    }
    private static boolean validBase(int base) { return base == 2 || base == 8 || base == 10 || base == 16; }
}
