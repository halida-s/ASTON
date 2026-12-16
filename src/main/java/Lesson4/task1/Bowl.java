package Lesson4.task1;

public class Bowl {
    private int food;

    public Bowl(int food) {
        if (food >= 0) {
            this.food = food;
        } else {
            this.food = 0;
        }
    }

    public void addFood(int amount) {
        if (amount > 0) {
            food += amount;
        }
    }

    public boolean decreaseFood(int amount) {
        if (amount <= 0 || food < amount) {
            return false;
        }
        food -= amount;
        return true;
    }

    public int getFood() {
        return this.food;
    }


}
