import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class FactorialCalculationTest {
    private MathCalculation mathCalculation;

    @BeforeEach
    public void setUp() {
        mathCalculation = new MathCalculation();
    }

    @DisplayName("Факториал положительного числа")
    @ParameterizedTest
    @CsvSource({
            "1 , 1",
            "2 , 2",
            "3, 6",
            "5 , 120",
            "6 , 720",
            "20 , 2432902008176640000"
    })
    public void testFactorialOfNumber(int number, long expectedResult) {
        long actualResult = mathCalculation.factorialOfNumber(number);
        assertEquals(expectedResult, actualResult, "Неверно вычислен факториал числа " + number);
    }

    @DisplayName("Факториал нуля")
    @Test
    public void testFactorialOf0() {
        long expectedResult = 1;
        long actualResult = mathCalculation.factorialOfNumber(0);
        assertEquals(expectedResult, actualResult, "Неверно вычислен факториал числа 0");
    }

    @DisplayName("Факториал негативного числа")
    @ParameterizedTest
    @ValueSource(ints = {-1, -2, -3, -4})
    public void testFactorialOfNegativeNumber(int number) {
        assertThrows(IllegalArgumentException.class, () -> {
            mathCalculation.factorialOfNumber(number);
        });
    }

}
