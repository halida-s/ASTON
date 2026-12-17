package Lesson5;

public class MyArraySizeException extends Exception{
    public MyArraySizeException() {
        super("Неверный размер массива! Ожидается массив 4х4.");
    }
}
