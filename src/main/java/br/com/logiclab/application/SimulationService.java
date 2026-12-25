package br.com.logiclab.application;

import java.util.Objects;

public final class SimulationService {
    private final SimulationEngine engine;
    public SimulationService(SimulationEngine engine) {
        this.engine = Objects.requireNonNull(engine);
    }
    public String execute(SimulationRequest request) throws Exception {
        return engine.execute(Objects.requireNonNull(request));
    }
}
