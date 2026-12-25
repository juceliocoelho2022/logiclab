package br.com.logiclab.application;

import java.util.List;
import java.util.Objects;

public record SimulationRequest(String mode, List<String> arguments) {
    public SimulationRequest {
        Objects.requireNonNull(mode);
        arguments = List.copyOf(arguments);
        int expected = switch (mode) {
            case "logic", "convert" -> 3;
            case "variables", "condition", "loop" -> 2;
            default -> throw new IllegalArgumentException("Modo inválido");
        };
        if (arguments.size() != expected) throw new IllegalArgumentException("Quantidade de argumentos inválida");
    }
}
