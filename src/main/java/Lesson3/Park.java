package Lesson3;

public class Park {
    class Attraction {
        private String name;
        private String operatingHours;
        private int price;

        public Attraction(String name, String operatingHours, int price) {
            this.name = name;
            this.operatingHours = operatingHours;
            this.price = price;
        }

        public void printInfo() {
            System.out.println("Название аттракциона: " + name + ", время работы: " + operatingHours
            + ", стоимость: " + price);
        }
    }

    public static void main(String[] args) {
        Park park = new Park();
        Park.Attraction attraction = park.new Attraction("Колесо обозрения",
                "c 10:00 до 22:00", 250);
        Park.Attraction attraction1 = park.new Attraction("Американские горки",
                "c 18:00 до 22:00", 300);

        attraction.printInfo();
        attraction1.printInfo();
    }
}
