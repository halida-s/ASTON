import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SumCalculationTest {
    private MathCalculation mathCalculation;

    @BeforeEach
    public void setUp() {
        mathCalculation = new MathCalculation();
    }

    @DisplayName("Сумма двух положительных чисел")
    @ParameterizedTest
    @CsvSource({
            "2, 3, 5",
            "15, 24, 39",
            "7, 4, 11",
            "9, 100, 109"
    })
    public void testSumOfPositiveNumbers(int a, int b, int expectedResult) {
        int actualResult = mathCalculation.sum(a, b);
        assertEquals(expectedResult, actualResult, "Сумма чисел вычислена неверно");
    }

    @DisplayName("Сумма двух отрицательных чисел")
    @ParameterizedTest
    @CsvSource({
            "-2, -3, -5",
            "-15, -24, -39",
            "-7, -4, -11",
            "-9, -100, -109"
    })
    public void testSumOfNegativeNumbers(int a, int b, int expectedResult) {
        int actualResult = mathCalculation.sum(a, b);
        assertEquals(expectedResult, actualResult, "Сумма чисел вычислена неверно");
    }

    @DisplayName("Сумма положительных и отрицательных чисел")
    @ParameterizedTest
    @CsvSource({
            "-2, 3, 1",
            "15, -24, -9",
            "-7, 4, -3",
            "9, -100, -91"
    })
    public void testSumOfPositiveAndNegativeNumbers(int a, int b, int expectedResult) {
        int actualResult = mathCalculation.sum(a, b);
        assertEquals(expectedResult, actualResult, "Сумма чисел вычислена неверно");
    }

    @DisplayName("Сумма чисел/числа равного нулю")
    @ParameterizedTest
    @CsvSource({
            "-2, 0, -2",
            "0, -32, -32",
            "0, 24, 24",
            "95, 0, 95",
            "0, 0, 0"
    })
    public void testSumOfNumbers0(int a, int b, int expectedResult) {
        int actualResult = mathCalculation.sum(a, b);
        assertEquals(expectedResult, actualResult, "Сумма чисел вычислена неверно");
    }

    @DisplayName("Сумма граничных значений int")
    @ParameterizedTest
    @CsvSource({
            "2147483647, 0, 2147483647",
            "2147483646, 1, 2147483647",
            "-2147483648, 0, -2147483648",
            "-2147483647, -1, -2147483648"
    })
    public void testSumOfIntBoundaryValue(int a, int b, int expectedResult) {
        int actualResult = mathCalculation.sum(a, b);
        assertEquals(expectedResult, actualResult, "Сумма граничных значений вычислена неверно");
    }

}
