package br.com.logiclab.adapter;

import br.com.logiclab.application.SimulationEngine;
import java.util.Objects;

public final class EngineFactory {
    public enum Kind { JAVA, PYTHON }
    private EngineFactory() { }
    public static SimulationEngine create(Kind kind, String executable) {
        return switch (Objects.requireNonNull(kind)) {
            case JAVA -> new JavaEngine();
            case PYTHON -> new PythonEngine(executable);
        };
    }
}
