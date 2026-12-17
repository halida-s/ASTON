package Lesson5;

public class Main {
    public static void main(String[] args) {
        ExceptionDemo exceptionDemo = new ExceptionDemo();
        try {
            String[][] arr = {
                    {"10", "20", "30", "40"},
                    {"5", "15", "25", "35"},
                    {"1", "2", "3", "4"},
                    {"100", "200", "300", "400"}
            };
            System.out.println("Сумма элементов: " + exceptionDemo.sumAllNumberInArray(arr));
        } catch (MyArraySizeException e) {
            System.out.println("Ошибка размера массива: " + e.getMessage());
        } catch (MyArrayDataException e) {
            System.out.println("Ошибка данных: " + e.getMessage());
        }

        exceptionDemo.checkArrayIndex();
    }
}
