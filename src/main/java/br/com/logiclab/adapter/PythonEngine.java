package br.com.logiclab.adapter;

import br.com.logiclab.application.SimulationEngine;
import br.com.logiclab.application.SimulationRequest;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

public final class PythonEngine implements SimulationEngine {
    private final String executable;
    public PythonEngine(String executable) {
        this.executable = Objects.requireNonNull(executable);
    }
    @Override public String execute(SimulationRequest request) throws Exception {
        var command = new ArrayList<String>();
        command.add(executable);
        command.add("python/logic_engine.py");
        command.add("--hex");
        command.add(HexFormat.of().formatHex(request.mode().getBytes(StandardCharsets.UTF_8)));
        for (String arg : request.arguments()) command.add(HexFormat.of().formatHex(arg.getBytes(StandardCharsets.UTF_8)));
        var temp = Files.createTempFile("logiclab-", ".txt");
        Process process = null;
        try {
            var builder = new ProcessBuilder(command).redirectErrorStream(true).redirectOutput(temp.toFile());
            builder.environment().put("PYTHONIOENCODING", "utf-8");
            process = builder.start();
            if (!process.waitFor(10, TimeUnit.SECONDS)) throw new IllegalStateException("Tempo limite excedido");
            String result = Files.readString(temp, StandardCharsets.UTF_8);
            if (process.exitValue() != 0) throw new IllegalArgumentException(result);
            return result.replace("\r\n", "\n").stripTrailing();
        } finally {
            if (process != null && process.isAlive()) {
                process.destroyForcibly();
                process.waitFor(2, TimeUnit.SECONDS);
            }
            Files.deleteIfExists(temp);
        }
    }
}
