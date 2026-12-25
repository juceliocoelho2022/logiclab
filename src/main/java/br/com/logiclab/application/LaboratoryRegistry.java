package br.com.logiclab.application;

import java.util.List;

public final class LaboratoryRegistry {
    public record Laboratory(String mode, String title, int arity) { }
    private static final List<Laboratory> LABS = List.of(
            new Laboratory("logic", "Lógica booleana", 3),
            new Laboratory("convert", "Sistemas numéricos", 3),
            new Laboratory("variables", "Variáveis", 2),
            new Laboratory("condition", "Condicionais", 2),
            new Laboratory("loop", "Repetições", 2),
            new Laboratory("bubble", "Bubble Sort", 2),
            new Laboratory("selection", "Selection Sort", 2),
            new Laboratory("insertion", "Insertion Sort", 2),
            new Laboratory("linear", "Busca linear", 2),
            new Laboratory("binary", "Busca binária", 2),
            new Laboratory("merge", "Merge Sort", 2),
            new Laboratory("quick", "Quick Sort", 2));
    private LaboratoryRegistry() { }
    public static List<Laboratory> all() { return LABS; }
    public static Laboratory require(String mode) {
        return LABS.stream().filter(lab -> lab.mode().equals(mode)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Modo inválido"));
    }
}
