import java.util.Arrays;

public class Lesson_2 {
    public static void main(String[] args) {
        printThreeWords();
        checkSumSign();
        printColor();
        compareNumbers();
        System.out.println(checkSumOn10Before20(-10, 30));
        checkNumberIsPositive(19);
        System.out.println(checkNumberIsNegative(-44));
        printString("Привет, Мир!", 4);
        System.out.println(isLeapYear(1328));
        changeNumberInArray();
        fillArray();
        multiplyNumberLessThanSix();
        createTwoDimensionalArray();
        System.out.println(Arrays.toString(createOneDimensionalArray(5,8)));
    }

    // 1. Вывести три слова: Orange, Banana, Apple
    public static void printThreeWords() {
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");
    }

    // 2. Проверить сумму двух чисел
    public static void checkSumSign() {
        int a = 4;
        int b = 3;
        int sum = a + b;
        if (sum >= 0) {
            System.out.println("Сумма положительная");
        } else {
            System.out.println("Сумма отрицательная");
        }
    }

    // 3. Проверка значения и вывод цвета
    public static void printColor() {
        int value = 15;
        if (value <= 0) {
            System.out.println("Красный");
        } else if (value <= 100) {
            System.out.println("Желтый");
        } else {
            System.out.println("Зеленый");
        }
    }

    // 4. Сравнение двух чисел
    public static void compareNumbers() {
        int a = 20;
        int b = -10;
        if (a >= b) {
            System.out.println("a >= b");
        } else {
            System.out.println("a < b");
        }
    }

    // 5. Проверка суммы двух чисел на попадание в диапазон от 10 до 20
    public static boolean checkSumOn10Before20(int a, int b) {
        int sum = a + b;
        return sum >= 10 && sum <= 20;
    }

    // 6. Проверка положительности числа
    public static void checkNumberIsPositive(int x) {
        if (x >= 0) {
            System.out.println("Число положительное");
        } else {
            System.out.println("Число отрицательное");
        }
    }

    // 7. Проверка отрицательности числа
    public static boolean checkNumberIsNegative(int y) {
        return y < 0;
    }

    // 8. Напечатать строку определенное количество раз
    public static void printString(String string, int n) {
        for (int i = 0; i < n; i++) {
            System.out.println(string);
        }
    }

    // 9. Определение високосного года
    public static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    // 10. Заменить значения в массиве.
    public static void changeNumberInArray() {
        int[] array = {1, 1, 0, 0, 1, 0, 1, 1, 0, 0};
        for (int i = 0; i < array.length; i++) {
            if (array[i] == 0) {
                array[i] = 1;
            } else {
                array[i] = 0;
            }
        }
        System.out.println(Arrays.toString(array));
    }

    // 11. Задать пустой массив и заполнить значениями от 1 до 100
    public static void fillArray() {
        int[] arr = new int[100];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i + 1;
        }
        System.out.println(Arrays.toString(arr));
    }

    //12. Задать массив, пройти по нему циклом, и числа меньшие 6 умножить на 2;
    public static void multiplyNumberLessThanSix() {
        int[] arr = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 6) {
                arr[i] *= 2;
            }
        }
        System.out.println(Arrays.toString(arr));
    }

    // 13. Создать квадратный двумерный целочисленный массив и заполнить его.
    public static void createTwoDimensionalArray (){
        int [][] arr = new int[5][5];
        for (int i = 0; i < arr.length; i++) {
            arr[i][i] = 1;
            arr[i][arr.length - 1 - i] = 1;
            System.out.println(Arrays.toString(arr[i]));
        }
    }

    //14. Написать метод, принимающий на вход два аргумента и возвращающий одномерный массив
    public static int[] createOneDimensionalArray (int len, int initialValue) {
        int[] arr = new int[len];
        for (int i = 0; i < arr.length; i++){
            arr[i] = initialValue;
        }
        return arr;
    }
}