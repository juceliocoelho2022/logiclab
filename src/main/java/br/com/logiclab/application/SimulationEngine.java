package br.com.logiclab.application;

@FunctionalInterface
public interface SimulationEngine {
    String execute(SimulationRequest request) throws Exception;
}
