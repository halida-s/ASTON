package Lesson4.task2;

public interface Calculation {
    double perimeter();

    double square();

    default void printInfo() {
        System.out.println("Периметр: " + perimeter());
        System.out.println("Площадь: " + square());
    }
}
