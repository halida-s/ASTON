package Lesson4.task1;

public class Animal {
    static int animalCount = 0;
    private String name;

    public Animal(String name) {
        this.name = name;
        animalCount++;
    }

    public String getName() {
        return name;
    }

    public void run(int meter) {
        System.out.println("Животное бежит " + meter + " метров");
    }

    public void swim(int meter) {
        System.out.println("Животное плывет " + meter + " метров");
    }
}
