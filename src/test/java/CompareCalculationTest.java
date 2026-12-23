import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class CompareCalculationTest {
    private MathCalculation mathCalculation;

    @BeforeMethod
    public void setUp() {
        mathCalculation = new MathCalculation();
    }

    @DataProvider
    public Object[][] positiveNumbers() {
        return new Object[][]{
                {12, 4, 12},
                {36, 22, 36},
                {18, 692, 692},
                {121, 11, 121}
        };
    }

    @Test(dataProvider = "positiveNumbers", description = "Сравнение двух положительных чисел")
    public void testCompareOfPositiveNumbers(int x, int y, int expectedResult) {
        int actualResult = mathCalculation.compare(x, y);
        assertEquals(expectedResult, actualResult, "Сравнение чисел выполнено неверно");
    }

    @DataProvider
    public Object[][] negativeNumbers() {
        return new Object[][]{
                {-12, -4, -4},
                {-36, -22, -22},
                {-18, -692, -18},
                {-121, -11, -11}
        };
    }

    @Test(dataProvider = "negativeNumbers", description = "Сравнение двух отрицательных чисел")
    public void testCompareOfNegativeNumbers(int x, int y, int expectedResult) {
        int actualResult = mathCalculation.compare(x, y);
        assertEquals(expectedResult, actualResult, "Сравнение чисел выполнено неверно");
    }

    @DataProvider
    public Object[][] positiveAndNegativeNumbers() {
        return new Object[][]{
                {-12, 4, 4},
                {36, -22, 36},
                {-18, 692, 692},
                {121, -11, 121}
        };
    }

    @Test(dataProvider = "positiveAndNegativeNumbers", description = "Сравнение положительных и отрицательных чисел")
    public void testCompareOfPositiveAndNegativeNumbers(int x, int y, int expectedResult) {
        int actualResult = mathCalculation.compare(x, y);
        assertEquals(expectedResult, actualResult, "Сравнение чисел выполнено неверно");
    }

    @DataProvider
    public Object[][] numbersForCompWithZero() {
        return new Object[][]{
                {12, 0, 12},
                {0, 56, 56},
                {-18, 0, 0},
                {0, -83, 0}
        };
    }

    @Test(dataProvider = "numbersForCompWithZero", description = "Сравнение чисел с нулём")
    public void testCompareNumbersWithZero(int x, int y, int expectedResult) {
        int actualResult = mathCalculation.compare(x, y);
        assertEquals(expectedResult, actualResult, "Сравнение чисел выполнено неверно");
    }

    @DataProvider
    public Object[][] equalNumbers() {
        return new Object[][]{
                {53, 53, 53},
                {36, 36, 36},
                {-18, -18, -18},
                {-93, -93, -93},
                {0, 0, 0}
        };
    }

    @Test(dataProvider = "equalNumbers", description = "Сравнение одинаковых чисел")
    public void testCompareOfEqualNumbers(int x, int y, int expectedResult) {
        int actualResult = mathCalculation.compare(x, y);
        assertEquals(expectedResult, actualResult, "Сравнение чисел выполнено неверно");
    }

    @DataProvider
    public Object[][] boundaryNumbers() {
        return new Object[][]{
                {Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE},
                {Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE},
                {Integer.MIN_VALUE, 0, 0},
                {Integer.MAX_VALUE, 0, Integer.MAX_VALUE}
        };
    }

    @Test(dataProvider = "boundaryNumbers", description = "Сравнение граничных значений int")
    public void testCompareBoundaryNumbers(int x, int y, int expectedResult) {
        int actualResult = mathCalculation.compare(x, y);
        assertEquals(expectedResult, actualResult, "Сравнение граничных значений выполнено неверно");
    }

}
