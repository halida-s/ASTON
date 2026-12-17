package Lesson5;

public class ExceptionDemo {
    public void createArray(String[][] arr) throws MyArraySizeException {
        if (arr.length != 4) {
            throw new MyArraySizeException();
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].length != 4) {
                throw new MyArraySizeException();
            }
        }
    }

    public int sumAllNumberInArray(String[][] arr) throws MyArrayDataException, MyArraySizeException {
        createArray(arr);
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                try {
                    int number = Integer.parseInt(arr[i][j]);
                    sum += number;
                } catch (NumberFormatException e) {
                    throw new MyArrayDataException("Некорректные данные в ячейке [" + i + "]" +
                            "[" + j + "]: " + arr[i][j]
                    );
                }
            }
        }
        return sum;
    }

    public void checkArrayIndex() {
        try {
            int[] number = {1, 2, 3, 4, 5};
            System.out.println(number[6]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Выход за границы массива!");
        }
    }
}




