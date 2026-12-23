import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class DivideCalculationTest {
    private MathCalculation mathCalculation;

    @BeforeMethod
    public void setUp() {
        mathCalculation = new MathCalculation();
    }

    @DataProvider
    public Object[][] positiveNumbers() {
        return new Object[][]{
                {12, 4, 3},
                {36, 2, 18},
                {18, 6, 3},
                {121, 11, 11}
        };
    }

    @Test(dataProvider = "positiveNumbers", description = "Деление двух положительных чисел")
    public void testDivideOfPositiveNumbers(int a, int b, int expectedResult) {
        int actualResult = mathCalculation.divide(a, b);
        assertEquals(expectedResult, actualResult, "Деление чисел вычислено неверно");
    }

    @DataProvider
    public Object[][] negativeNumbers() {
        return new Object[][]{
                {-12, -4, 3},
                {-36, -2, 18},
                {-18, -6, 3},
                {-121, -11, 11}
        };
    }

    @Test(dataProvider = "negativeNumbers", description = "Деление двух отрицательных чисел")
    public void testDivideOfNegativeNumbers(int a, int b, int expectedResult) {
        int actualResult = mathCalculation.divide(a, b);
        assertEquals(expectedResult, actualResult, "Деление чисел вычислено неверно");
    }

    @DataProvider
    public Object[][] positiveAndNegativeNumbers() {
        return new Object[][]{
                {-12, 4, -3},
                {36, -2, -18},
                {-18, 6, -3},
                {121, -11, -11}
        };
    }

    @Test(dataProvider = "positiveAndNegativeNumbers", description = "Деление положительных и отрицательных чисел")
    public void testDivideOfPositiveAndNegativeNumbers(int a, int b, int expectedResult) {
        int actualResult = mathCalculation.divide(a, b);
        assertEquals(expectedResult, actualResult, "Деление чисел вычислено неверно");
    }

    @DataProvider
    public Object[][] numbersForDivWithRemainder() {
        return new Object[][]{
                {10, 3, 3},
                {17, 5, 3},
                {-10, 3, -3},
                {97, -2, -48}
        };
    }

    @Test(dataProvider = "numbersForDivWithRemainder", description = "Деление чисел с остатком")
    public void testDivideWithRemainder(int a, int b, int expectedResult) {
        int actualResult = mathCalculation.divide(a, b);
        assertEquals(expectedResult, actualResult, "Деление чисел вычислено неверно");
    }

    @DataProvider
    public Object[][] numbersWithZero() {
        return new Object[][]{
                {10, 0},
                {934, 0},
                {-850, 0},
                {-7, 0}
        };
    }

    @Test(dataProvider = "numbersWithZero", description = "Деление на ноль",
            expectedExceptions = ArithmeticException.class)
    public void testDivideOn0(int a, int b) {
        mathCalculation.divide(a, b);
    }

}
