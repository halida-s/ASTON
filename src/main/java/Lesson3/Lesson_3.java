package Lesson3;

public class Lesson_3 {
    public static void main(String[] args) {
        Product[] productsArray = new Product[5];
        productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025",
                "Samsung Corp.", "Korea", 5599, true);
        productsArray[1] = new Product("Xiaomi Redmi 10", "21.11.2021",
                "Xiaomi", "China", 3211, false);
        productsArray[2] = new Product("Apple iPhone 15", "15.09.2023",
                "Apple Inc.", "USA", 79999, true);
        productsArray[3] = new Product("Sony WH-1000XM5", "12.05.2022",
                "Sony Corporation", "Japan", 28990, false);
        productsArray[4] = new Product("Lenovo IdeaPad 5", "03.08.2024",
                "Lenovo Group", "China", 64990, true);

        for (int i = 0; i < productsArray.length; i++) {
            productsArray[i].printInfo();
            System.out.println();
        }
    }
    }
