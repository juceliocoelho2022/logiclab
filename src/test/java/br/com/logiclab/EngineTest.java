package br.com.logiclab;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.Arguments;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EngineTest {
    static Stream<Arguments> truthTable() {
        String[] expected = {"0001", "0111", "1100", "0110", "1110", "1000", "1101", "1001"};
        return Stream.of(Engine.Op.values()).flatMap(op -> java.util.stream.IntStream.range(0, 4)
                .mapToObj(i -> Arguments.of(op, i >= 2, i % 2 == 1, expected[op.ordinal()].charAt(i) == '1')));
    }
    @ParameterizedTest @MethodSource("truthTable")
    void calculates(Engine.Op op, boolean a, boolean b, boolean expected) {
        assertEquals(expected, Engine.calculate(a, b, op));
    }
    @ParameterizedTest @CsvSource({"FF,16,10,255", "-42,10,2,-101010", "77,8,10,63", "101,2,16,5", "+0010,10,16,A"})
    void converts(String value, int from, int to, String expected) {
        assertEquals(expected, Engine.convert(value, from, to));
    }
    @ParameterizedTest @ValueSource(strings = {"１２", "١٢", "1_0", "", "A", "0xFF"})
    void rejectsInvalidDecimal(String value) {
        assertThrows(NumberFormatException.class, () -> Engine.convert(value, 10, 2));
    }
    @ParameterizedTest @CsvSource({"3,2", "10,3"})
    void rejectsInvalidBase(int from, int to) {
        assertThrows(IllegalArgumentException.class, () -> Engine.convert("1", from, to));
    }
}
