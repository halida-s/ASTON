package Lesson4.task1;

public class Dog extends Animal {
    static int dogCount = 0;

    public Dog(String name) {
        super(name);
        dogCount++;
    }

    @Override
    public void run(int meter) {
        if (meter > 0 && meter <= 500) {
            System.out.println(getName() + " бежит " + meter + " метров");
        } else {
            System.out.println(getName() + " не может пробежать " + meter
                    + " м. Максимальная дистанция — 500 м.");
        }
    }

    @Override
    public void swim(int meter) {
        if (meter > 0 && meter <= 10) {
            System.out.println(getName() + " плывет " + meter + " метров");
        } else {
            System.out.println(getName() + " не может проплыть " + meter
                    + " м. Максимальная дистанция — 10 м.");
        }
    }
}
