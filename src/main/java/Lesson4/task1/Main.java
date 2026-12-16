package Lesson4.task1;

public class Main {
    public static void main(String[] args) {
        Cat cat = new Cat("Барсик");
        cat.run(100);
        cat.swim(10);

        Cat cat1 = new Cat("Мурлыка");
        cat1.run(10);
        cat1.swim(2);
        System.out.println("Создано котов: " + Cat.catCount);

        System.out.println();

        Dog dog = new Dog("Бобик");
        dog.run(450);
        dog.swim(15);
        Dog dog1 = new Dog("Рэкс");
        dog1.run(500);
        dog1.swim(9);
        System.out.println("Создано собак: " + Dog.dogCount);

        System.out.println();

        System.out.println("Всего животных создано: " + Animal.animalCount);

        System.out.println();

        Bowl bowl = new Bowl(40);
        Cat[] cats = {
                new Cat("Пушистик"),
                new Cat("Мурзик"),
                new Cat("Рыжик")
        };

        for (int i = 0; i < cats.length; i++) {
            cats[i].eat(bowl, 15);
        }

        for (int i = 0; i < cats.length; i++) {
            System.out.println(cats[i].getName() + " сыт: " + cats[i].isFull());
        }

        System.out.println("Осталось еды в миске: " + bowl.getFood());

        bowl.addFood(10);
        System.out.println("Осталось еды в миске: " + bowl.getFood());


    }
}
