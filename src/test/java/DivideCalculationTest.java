import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DivideCalculationTest {
    private MathCalculation mathCalculation;

    @BeforeEach
    public void setUp() {
        mathCalculation = new MathCalculation();
    }

    @DisplayName("Деление положительных чисел")
    @ParameterizedTest
    @CsvSource({
            "12 , 4, 3",
            "36 , 2, 18",
            "18, 6, 3",
            "121, 11, 11"
    })
    public void testDivideOfPositiveNumbers(int a, int b, int expectedResult) {
        int actualResult = mathCalculation.divide(a, b);
        assertEquals(expectedResult, actualResult, "Деление чисел вычислено неверно");
    }

    @DisplayName("Деление отрицательных чисел")
    @ParameterizedTest
    @CsvSource({
            "-12 , -4, 3",
            "-36 , -2, 18",
            "-18, -6, 3",
            "-121, -11, 11"
    })
    public void testDivideOfNegativeNumbers(int a, int b, int expectedResult) {
        int actualResult = mathCalculation.divide(a, b);
        assertEquals(expectedResult, actualResult, "Деление чисел вычислено неверно");
    }

    @DisplayName("Деление положительных и отрицательных чисел")
    @ParameterizedTest
    @CsvSource({
            "-12 , 4, -3",
            "36 , -2, -18",
            "-18, 6, -3",
            "121, -11, -11"
    })
    public void testDivideOfPositiveNegativeNumbers(int a, int b, int expectedResult) {
        int actualResult = mathCalculation.divide(a, b);
        assertEquals(expectedResult, actualResult, "Деление чисел вычислено неверно");
    }

    @DisplayName("Деление чисел c остатком")
    @ParameterizedTest
    @CsvSource({
            "10, 3, 3",
            "17, 5, 3",
            "-10, 3, -3"
    })
    public void testDivideWithRemainder(int a, int b, int expectedResult) {
        int actualResult = mathCalculation.divide(a, b);
        assertEquals(expectedResult, actualResult);
    }

    @DisplayName("Деление на ноль")
    @ParameterizedTest
    @CsvSource({
            "6, 0",
            "543, 0",
            "-10, 0",
            "-792, 0"
    })
    public void testDivideOn0(int a, int b) {
        assertThrows(ArithmeticException.class, () -> {
            mathCalculation.divide(a, b);
        }, "Деление на ноль запрещено");
    }

}


