package Lesson4.task2;

public class Triangle extends Figure implements Calculation {
    private double base;
    private double b;
    private double c;
    private double height;

    public Triangle(String fillColor, String borderColor, double base, double b, double c, double height) {
        super(fillColor, borderColor);
        this.base = base;
        this.b = b;
        this.c = c;
        this.height = height;
    }

    @Override
    public double perimeter() {
        return base + b + c;
    }

    @Override
    public double square() {
        return (base * height) / 2;
    }
}
