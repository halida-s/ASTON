import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class MultiplyCalculationTest {
    private MathCalculation mathCalculation;

    @BeforeMethod
    public void setUp() {
        mathCalculation = new MathCalculation();
    }

    @DataProvider
    public Object[][] positiveNumbers() {
        return new Object[][]{
                {5, 5, 25},
                {6, 4, 24},
                {9, 11, 99},
                {500, 4, 2000}
        };
    }

    @Test(dataProvider = "positiveNumbers", description = "Умножение двух положительных чисел")
    public void testMultiplyOfPositiveNumbers(int a, int b, int expectedResult) {
        int actualResult = mathCalculation.multiply(a, b);
        assertEquals(expectedResult, actualResult, "Умножение чисел вычислено неверно");
    }

    @DataProvider
    public Object[][] negativeNumbers() {
        return new Object[][]{
                {-2, -3, 6},
                {-8, -2, 16},
                {-71, -1, 71},
                {-13, -13, 169}
        };
    }

    @Test(dataProvider = "negativeNumbers", description = "Умножение двух отрицательных чисел")
    public void testMultiplyOfNegativeNumbers(int a, int b, int expectedResult) {
        int actualResult = mathCalculation.multiply(a, b);
        assertEquals(expectedResult, actualResult, "Умножение чисел вычислено неверно");
    }

    @DataProvider
    public Object[][] positiveAndNegativeNumbers() {
        return new Object[][]{
                {-4, 3, -12},
                {3, -102, -306},
                {-9, 11, -99},
                {63, -5, -315}
        };
    }

    @Test(dataProvider = "positiveAndNegativeNumbers", description = "Умножение положительных и отрицательных чисел")
    public void testMultiplyOfPositiveAndNegativeNumbers(int a, int b, int expectedResult) {
        int actualResult = mathCalculation.multiply(a, b);
        assertEquals(expectedResult, actualResult, "Умножение чисел вычислено неверно");
    }

    @DataProvider
    public Object[][] numbersWithZero() {
        return new Object[][]{
                {-2, 0, 0},
                {0, -32, 0},
                {0, 24, 0},
                {95, 0, 0},
                {0, 0, 0}
        };
    }

    @Test(dataProvider = "numbersWithZero", description = "Умножение чисел/числа равного нулю")
    public void testMultiplyNumbersWithZero(int a, int b, int expectedResult) {
        int actualResult = mathCalculation.multiply(a, b);
        assertEquals(expectedResult, actualResult, "Умножение чисел вычислено неверно");
    }

    @DataProvider
    public Object[][] boundaryNumbers() {
        return new Object[][]{
                {2147483647, 0, 0},
                {2147483647, 1, 2147483647},
                {-2147483648, 0, 0},
                {-2147483648, 1, -2147483648}
        };
    }

    @Test(dataProvider = "boundaryNumbers", description = "Умножение граничных значений int")
    public void testMultiplyOfIntBoundaryValue(int a, int b, int expectedResult) {
        int actualResult = mathCalculation.multiply(a, b);
        assertEquals(expectedResult, actualResult, "Умножение чисел вычислено неверно");
    }

}
