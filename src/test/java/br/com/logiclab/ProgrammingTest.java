package br.com.logiclab;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ProgrammingTest {
    @Test void variables() {
        assertEquals("a = 1000000\nb = -1000000\nsoma = 0\nproduto = -1000000000000", Programming.simulate("variables", "1000000", "-1000000"));
    }
    @ParameterizedTest @CsvSource({"5,3,A maior", "3,5,B maior", "5,5,Iguais"})
    void conditions(String a, String b, String expected) {
        assertTrue(Programming.simulate("condition", a, b).endsWith("Resultado: " + expected));
    }
    @ParameterizedTest @CsvSource({"0,0", "3,6", "100,5050"})
    void loops(String n, int sum) {
        assertTrue(Programming.simulate("loop", n, "0").endsWith("Resultado: " + sum));
    }
    @ParameterizedTest @ValueSource(strings = {"-1", "101", "1000001", "１２", "abc"})
    void rejectsInvalidLoop(String n) {
        assertThrows(IllegalArgumentException.class, () -> Programming.simulate("loop", n, "0"));
    }
    @Test void rejectsUnknownMode() {
        assertThrows(IllegalArgumentException.class, () -> Programming.simulate("unknown", "1", "2"));
    }
}
