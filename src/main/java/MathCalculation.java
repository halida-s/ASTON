public class MathCalculation {
    public long factorialOfNumber(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("Число не должно быть отрицательным!");
        }
        long factorial = 1;
        for (int i = 1; i <= number; i++) {
            factorial *= i;
        }
        return factorial;
    }

    public double squareOfTriangle(double side, double high) {
        if (side <= 0 || high <= 0) {
            throw new IllegalArgumentException("Основание и высота должны быть положительными");
        }
        return (double) (side * high) / 2;
    }

    public int sum(int a, int b) {
        return a + b;
    }

    public int substraction(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("На ноль делить нельзя!");
        }
        return a / b;
    }

    public int compare(int x, int y) {
        return Math.max(x, y);
    }
}
