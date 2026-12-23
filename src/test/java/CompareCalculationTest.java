import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CompareCalculationTest {
    private MathCalculation mathCalculation;

    @BeforeEach
    public void setUp() {
        mathCalculation = new MathCalculation();
    }

    @DisplayName("Сравнение положительных чисел")
    @ParameterizedTest
    @CsvSource({
            "4, 6, 6",
            "17, 25, 25",
            "96, 32, 96",
            "701, 432, 701"
    })
    public void testComparePositiveNumbers(int x, int y, int expectedResult) {
        int actualResult = mathCalculation.compare(x, y);
        assertEquals(expectedResult, actualResult, "Сравнение чисел выполнено неверно");
    }

    @DisplayName("Сравнение отрицательных чисел")
    @ParameterizedTest
    @CsvSource({
            "-4, -6, -4",
            "-17, -25, -17",
            "-96, -32, -32",
            "-701, -432, -432"
    })
    public void testCompareNegativeNumbers(int x, int y, int expectedResult) {
        int actualResult = mathCalculation.compare(x, y);
        assertEquals(expectedResult, actualResult, "Сравнение чисел выполнено неверно");
    }

    @DisplayName("Сравнение позитивных и негативных чисел")
    @ParameterizedTest
    @CsvSource({
            "40, -6, 40",
            "84, -23, 84",
            "-96, 1, 1",
            "-1, 32, 32"
    })
    public void testComparePositiveNegativeNumbers(int x, int y, int expectedResult) {
        int actualResult = mathCalculation.compare(x, y);
        assertEquals(expectedResult, actualResult, "Сравнение чисел выполнено неверно");
    }

    @DisplayName("Сравнение чисел c нулём")
    @ParameterizedTest
    @CsvSource({
            "0, -6, 0",
            "17, 0, 17",
            "-96, 0, 0",
            "0, 0, 0"
    })
    public void testCompareNumbers0(int x, int y, int expectedResult) {
        int actualResult = mathCalculation.compare(x, y);
        assertEquals(expectedResult, actualResult, "Сравнение чисел выполнено неверно");
    }

    @DisplayName("Сравнение одинаковых чисел")
    @ParameterizedTest
    @CsvSource({
            "5, 5, 5",
            "-10, -10, -10",
            "0, 0, 0",
            "2147483647, 2147483647, 2147483647"
    })
    public void testCompareEqualNumbers(int x, int y, int expectedResult) {
        int actualResult = mathCalculation.compare(x, y);
        assertEquals(expectedResult, actualResult,
                "Сравнение одинаковых чисел выполнено неверно");
    }

    @DisplayName("Сравнение граничных значений int")
    @ParameterizedTest
    @CsvSource({
            "2147483646, 2147483647, 2147483647",
            "-2147483648, -2147483647, -2147483647",
            "-2147483647, -2147483648, -2147483647",
            "2147483647, -2147483648, 2147483647",
            "-2147483648, 2147483647, 2147483647"
    })
    public void testCompareBoundaryNumbers(int x, int y, int expectedResult) {
        int actualResult = mathCalculation.compare(x, y);
        assertEquals(expectedResult, actualResult,
                "Сравнение граничных значений выполнено неверно");
    }

}
