import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class SumCalculationTest {
    private MathCalculation mathCalculation;

    @BeforeMethod
    public void setUp() {
        mathCalculation = new MathCalculation();
    }

    @DataProvider
    public Object[][] positiveNumbers() {
        return new Object[][]{
                {2, 3, 5},
                {15, 24, 39},
                {7, 4, 11},
                {9, 100, 109}
        };
    }

    @Test(dataProvider = "positiveNumbers", description = "Сумма двух положительных чисел")
    public void testSumOfPositiveNumbers(int a, int b, int expectedResult) {
        int actualResult = mathCalculation.sum(a, b);
        assertEquals(expectedResult, actualResult, "Сумма чисел вычислена неверно");
    }

    @DataProvider
    public Object[][] negativeNumbers() {
        return new Object[][]{
                {-2, -3, -5},
                {-15, -24, -39},
                {-7, -4, -11},
                {-9, -100, -109}
        };
    }

    @Test(dataProvider = "negativeNumbers", description = "Сумма двух отрицательных чисел")
    public void testSumOfNegativeNumbers(int a, int b, int expectedResult) {
        int actualResult = mathCalculation.sum(a, b);
        assertEquals(expectedResult, actualResult, "Сумма чисел вычислена неверно");
    }

    @DataProvider
    public Object[][] positiveAndNegativeNumbers() {
        return new Object[][]{
                {-2, 3, 1},
                {15, -24, -9},
                {-7, 4, -3},
                {9, -100, -91}
        };
    }

    @Test(dataProvider = "positiveAndNegativeNumbers", description = "Сумма положительных и отрицательных чисел")
    public void testSumOfPositiveAndNegativeNumbers(int a, int b, int expectedResult) {
        int actualResult = mathCalculation.sum(a, b);
        assertEquals(expectedResult, actualResult, "Сумма чисел вычислена неверно");
    }

    @DataProvider
    public Object[][] numbersWithZero() {
        return new Object[][]{
                {-2, 0, -2},
                {0, -32, -32},
                {0, 24, 24},
                {95, 0, 95},
                {0, 0, 0}
        };
    }

    @Test(dataProvider = "numbersWithZero", description = "Сумма чисел/числа равного нулю")
    public void testSumNumbersWithZero(int a, int b, int expectedResult) {
        int actualResult = mathCalculation.sum(a, b);
        assertEquals(expectedResult, actualResult, "Сумма чисел вычислена неверно");
    }

    @DataProvider
    public Object[][] boundaryNumbers() {
        return new Object[][]{
                {2147483647, 0, 2147483647},
                {2147483646, 1, 2147483647},
                {-2147483648, 0, -2147483648},
                {-2147483647, -1, -2147483648}
        };
    }

    @Test(dataProvider = "boundaryNumbers", description = "Сумма граничных значений int")
    public void testSumOfIntBoundaryValue(int a, int b, int expectedResult) {
        int actualResult = mathCalculation.sum(a, b);
        assertEquals(expectedResult, actualResult, "Сумма чисел вычислена неверно");
    }
}
