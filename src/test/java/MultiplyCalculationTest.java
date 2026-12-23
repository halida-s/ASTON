import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MultiplyCalculationTest {
    private MathCalculation mathCalculation;

    @BeforeEach
    public void setUp() {
        mathCalculation = new MathCalculation();
    }

    @DisplayName("Умножение двух положительных чисел")
    @ParameterizedTest
    @CsvSource({
            "5, 5, 25",
            "6, 4, 24",
            "9, 11, 99",
            "500, 4, 2000"
    })
    public void testMultiplyOfPositiveNumbers(int a, int b, int expectedResult) {
        int actualResult = mathCalculation.multiply(a, b);
        assertEquals(expectedResult, actualResult, "Умножение чисел вычислено неверно");
    }

    @DisplayName("Умножение двух отрицательных чисел")
    @ParameterizedTest
    @CsvSource({
            "-2, -3, 6",
            "-8, -2, 16",
            "-71, -1, 71",
            "-13, -13, 169"
    })
    public void testMultiplyOfNegativeNumbers(int a, int b, int expectedResult) {
        int actualResult = mathCalculation.multiply(a, b);
        assertEquals(expectedResult, actualResult, "Умножение чисел вычислено неверно");
    }

    @DisplayName("Умножение положительных и отрицательных чисел")
    @ParameterizedTest
    @CsvSource({
            "-4, 3, -12",
            "3, -102, -306",
            "-9, 11, -99",
            "63, -5, -315"
    })
    public void testMultiplyOfPositiveAndNegativeNumbers(int a, int b, int expectedResult) {
        int actualResult = mathCalculation.multiply(a, b);
        assertEquals(expectedResult, actualResult, "Умножение чисел вычислено неверно");
    }

    @DisplayName("Умножение чисел/числа равного нулю")
    @ParameterizedTest
    @CsvSource({
            "-2, 0, 0",
            "0, -32, 0",
            "0, 24, 0",
            "95, 0, 0",
            "0, 0, 0"
    })
    public void testMultiplyOfNumbers0(int a, int b, int expectedResult) {
        int actualResult = mathCalculation.multiply(a, b);
        assertEquals(expectedResult, actualResult, "Умножение чисел вычислено неверно");
    }

    @DisplayName("Умножение граничных значений int")
    @ParameterizedTest
    @CsvSource({
            "2147483647, 0, 0",
            "2147483647, 1, 2147483647",
            "-2147483648, 0, 0",
            "-2147483648, 1, -2147483648"
    })
    public void testMultiplyOfIntBoundaryValue(int a, int b, int expectedResult) {
        int actualResult = mathCalculation.multiply(a, b);
        assertEquals(expectedResult, actualResult, "Умножение граничных значений вычислено неверно");
    }
}
