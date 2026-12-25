package br.com.logiclab;

import br.com.logiclab.application.*;
import br.com.logiclab.adapter.JavaEngine;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

final class SimulationServiceTest {
    @Test void delegatesToInjectedPort() throws Exception {
        var request = new SimulationRequest("loop", List.of("3", "0"));
        var service = new SimulationService(actual -> {
            assertEquals(request, actual);
            return "fake";
        });
        assertEquals("fake", service.execute(request));
    }
    @Test void rejectsInvalidArity() {
        assertThrows(IllegalArgumentException.class, () -> new SimulationRequest("loop", List.of("3")));
    }
    @Test void javaAdapterConverts() throws Exception {
        assertEquals("255", new SimulationService(new JavaEngine()).execute(new SimulationRequest("convert", List.of("FF", "16", "10"))));
    }
    @Test void javaAdapterRejectsInvalidBit() {
        assertThrows(IllegalArgumentException.class, () -> new JavaEngine().execute(new SimulationRequest("logic", List.of("AND", "2", "0"))));
    }
}
