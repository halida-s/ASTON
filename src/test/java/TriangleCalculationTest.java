import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TriangleCalculationTest {
    private MathCalculation mathCalculation;

    @BeforeEach
    void setUp() {
        mathCalculation = new MathCalculation();
    }


    @DisplayName("Площадь треугольника при основании и/или высоте равными нулю")
    @ParameterizedTest
    @CsvSource({
            "0, 4.1",
            "6.1 , 0",
            "0 , 0"
    })
    public void testSquareOfTriangleHighSide0(double side, double high) {

        assertThrows(IllegalArgumentException.class, () -> {
            mathCalculation.squareOfTriangle(side, high);
        });

    }

    @DisplayName("Площадь треугольника при положительных значениях основании и высоты")
    @ParameterizedTest
    @CsvSource({
            "3.3, 2.2, 3.63",
            "2.9, 6.4, 9.28",
            "13.1, 7.7, 50.435",
            "0.1 , 0.2, 0.01"
    })
    public void testSquareOfTriangleForPositiveHighSide(double side, double high, double expectedResult) {
        double actualResult = mathCalculation.squareOfTriangle(side, high);
        assertEquals(expectedResult, actualResult, 0.0001, "Неверно вычислена площадь треугольника");
    }

    @DisplayName("Площадь треугольника при отрицательных значениях основании и высоты")
    @ParameterizedTest
    @CsvSource({
            "-1.2 , -2.1",
            "-5.1 , 3.2",
            "4.1 , -9.0"
    })
    public void testSquareOfTriangleForNegativeHighSide(double side, double high) {
        assertThrows(IllegalArgumentException.class, () -> {
            mathCalculation.squareOfTriangle(side, high);
        });
    }
}
