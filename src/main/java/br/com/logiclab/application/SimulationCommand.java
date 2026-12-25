package br.com.logiclab.application;

import java.util.Objects;

public record SimulationCommand(SimulationService service, SimulationRequest request) {
    public SimulationCommand {
        Objects.requireNonNull(service);
        Objects.requireNonNull(request);
    }
    public String execute() throws Exception { return service.execute(request); }
}
