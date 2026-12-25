package br.com.logiclab;

import br.com.logiclab.adapter.*;
import br.com.logiclab.application.*;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

final class DesignPatternsTest {
    @Test void factorySelectsJava() { assertInstanceOf(JavaEngine.class, EngineFactory.create(EngineFactory.Kind.JAVA, "python")); }
    @Test void factorySelectsPython() { assertInstanceOf(PythonEngine.class, EngineFactory.create(EngineFactory.Kind.PYTHON, "python")); }
    @Test void registryContainsTwelveLabs() { assertEquals(12, LaboratoryRegistry.all().size()); }
    @Test void registryRejectsUnknown() { assertThrows(IllegalArgumentException.class, () -> LaboratoryRegistry.require("unknown")); }
    @Test void commandDelegates() throws Exception {
        var request = new SimulationRequest("convert", List.of("FF", "16", "10"));
        assertEquals("255", new SimulationCommand(new SimulationService(new JavaEngine()), request).execute());
    }
}
