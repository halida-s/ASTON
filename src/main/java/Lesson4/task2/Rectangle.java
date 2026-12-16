package Lesson4.task2;

public class Rectangle extends Figure implements Calculation {
    private double a;
    private double b;

    public Rectangle(String fillColor, String borderColor, double a, double b) {
        super(fillColor, borderColor);
        this.a = a;
        this.b = b;
    }

    @Override
    public double perimeter() {
        return 2 * (a + b);
    }

    @Override
    public double square() {
        return a * b;
    }
}
