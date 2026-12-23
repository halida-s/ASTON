import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class TriangleCalculationTest {
    private MathCalculation mathCalculation;

    @BeforeMethod
    public void setUp() {
        mathCalculation = new MathCalculation();
    }

    @DataProvider
    public Object[][] numbers() {
        return new Object[][]{
                {3.3, 2.2, 3.63},
                {2.9, 6.4, 9.28},
                {13.1, 7.7, 50.435},
                {0.1, 0.2, 0.01}
        };
    }

    @Test(dataProvider = "numbers",
            description = "Площадь треугольника при положительных значениях основании и высоты")
    public void testSquareOfTriangleForPositiveSideHigh(double side, double high, double expectedResult) {
        double actualResult = mathCalculation.squareOfTriangle(side, high);
        assertEquals(expectedResult, actualResult, 0.0001, "Неверно вычислена площадь треугольника");
    }

    @DataProvider
    public Object[][] negativeNumbers() {
        return new Object[][]{
                {-1.2, -2.1},
                {-5.1, 3.2},
                {4.1, -9.0}
        };
    }

    @Test(dataProvider = "negativeNumbers",
            description = "Площадь треугольника при отрицательных значениях основании и высоты",
            expectedExceptions = IllegalArgumentException.class)
    public void testSquareOfTriangleForNegativeHighSide(double side, double high) {
        mathCalculation.squareOfTriangle(side, high);
    }

    @DataProvider
    public Object[][] numbersWithZero() {
        return new Object[][]{
                {0, 4.1},
                {6.1, 0},
                {0, 0}
        };
    }

    @Test(dataProvider = "numbersWithZero", description = "Площадь треугольника при основании и/или высоте равными нулю",
            expectedExceptions = IllegalArgumentException.class)
    public void testSquareOfTriangleHighSideZero(double side, double high) {
        mathCalculation.squareOfTriangle(side, high);
    }
}

