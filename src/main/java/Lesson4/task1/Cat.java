package Lesson4.task1;

public class Cat extends Animal {
    static int catCount = 0;
    private boolean isFull = false;

    public Cat(String name) {
        super(name);
        catCount++;
    }

    @Override
    public void run(int meter) {
        if (meter > 0 && meter <= 200) {
            System.out.println(getName() + " бежит " + meter + " метров");
        } else {
            System.out.println(getName() + " не может пробежать " + meter +
                    " м. Максимальная дистанция — 200 м.");
        }
    }

    @Override
    public void swim(int meter) {
        System.out.println(getName() + " не умеет плавать");
    }

    public void eat(Bowl bowl, int amount) {
        if (bowl.decreaseFood(amount)) {
            isFull = true;
        }
    }

    public boolean isFull() {
        return isFull;
    }
}


