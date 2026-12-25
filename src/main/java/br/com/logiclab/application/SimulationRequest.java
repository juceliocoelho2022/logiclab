package br.com.logiclab.application;

import java.util.List;
import java.util.Objects;

public record SimulationRequest(String mode, List<String> arguments) {
    public SimulationRequest {
        Objects.requireNonNull(mode);
        arguments = List.copyOf(arguments);
        int expected = LaboratoryRegistry.require(mode).arity();
        if (arguments.size() != expected) throw new IllegalArgumentException("Quantidade de argumentos inválida");
    }
}
