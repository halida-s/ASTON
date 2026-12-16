package Lesson4.task2;

public class Main {
    public static void main(String[] args) {
        Circle circle = new Circle("Красный", "Синий", 3.4);
        Rectangle rectangle = new Rectangle("Желтый", "Зеленый", 2.3, 4.3);
        Triangle triangle = new Triangle("Розовый", "Фиолетовый", 2.3, 4.3, 4.1,
                2.3);

        circle.printInfo();
        circle.printColor();
        rectangle.printInfo();
        rectangle.printColor();
        triangle.printInfo();
        triangle.printColor();
    }
}
