package br.com.logiclab;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;
final class AlgorithmsTest {
    @ParameterizedTest @ValueSource(strings={"bubble","selection","insertion","merge","quick"})
    void sorts(String mode) { assertTrue(Algorithms.execute(mode,"3,-1,3,0","0").contains("Resultado: [-1, 0, 3, 3]")); }
    @Test void linear() { assertTrue(Algorithms.execute("linear","3,1,2","1").endsWith("Encontrado: 1")); }
    @Test void binary() { assertTrue(Algorithms.execute("binary","1,2,3","2").endsWith("Encontrado: 1")); }
    @Test void absent() { assertTrue(Algorithms.execute("binary","1,2,3","4").endsWith("Encontrado: -1")); }
    @Test void unsorted() { assertThrows(IllegalArgumentException.class, () -> Algorithms.execute("binary","3,1","1")); }
    @Test void invalid() { assertThrows(IllegalArgumentException.class, () -> Algorithms.execute("bubble","1,,2","0")); }
}
