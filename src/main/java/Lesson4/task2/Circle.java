package Lesson4.task2;

public class Circle extends Figure implements Calculation {
    private double radius;

    public Circle(String fillColor, String borderColor, double radius) {
        super(fillColor, borderColor);
        this.radius = radius;
    }

    @Override
    public double perimeter() {
        return 2 * radius * Math.PI;
    }

    @Override
    public double square() {
        return Math.PI * radius * radius;
    }
}
