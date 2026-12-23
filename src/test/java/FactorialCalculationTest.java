import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class FactorialCalculationTest {
    private MathCalculation mathCalculation;

    @BeforeMethod
    public void setUp() {
        mathCalculation = new MathCalculation();
    }

    @DataProvider
    public Object[][] numbers() {
        return new Object[][]{
                {1, 1L},
                {2, 2L},
                {3, 6L},
                {5, 120L},
                {6, 720L},
                {20, 2432902008176640000L}
        };
    }

    @Test(dataProvider = "numbers", description = "Факториал положительного числа")
    public void testFactorialOfPositiveNumbers(int number, long expectedResult) {
        long actualResult = mathCalculation.factorialOfNumber(number);
        assertEquals(expectedResult, actualResult, "Неверно вычислен факториал числа " + number);
    }

    @DataProvider
    public Object[] negativeNumbers() {
        return new Object[]{
                -1, -2, -3, -4
        };
    }

    @Test(dataProvider = "negativeNumbers", description = "Факториал отрицательного числа",
            expectedExceptions = IllegalArgumentException.class)
    public void testFactorialOfNegativeNumbers(int number) {
        mathCalculation.factorialOfNumber(number);
    }

    @Test(description = "Факториал нуля")
    public void testFactorialOfZero() {
        long expectedResult = 1;
        long actualResult = mathCalculation.factorialOfNumber(0);
        assertEquals(expectedResult, actualResult, "Неверно вычислен факториал нуля");
    }

}


