package Lesson6.Task2;

public class Main {
        public static void main(String[] args) {
            TelephoneDirectory directory = new TelephoneDirectory();
            directory.add("Иванов", "+71234856321");
            directory.add("Бикчурина", "+76432345111");
            directory.add("Чуйкин", "+78493256182");
            directory.add("Петров" , "+78321450221");
            directory.add("Иванов", "+79284125675");
            directory.add("Иванов", "+79284121122");

            directory.get("Бикчурина");
            directory.get("Иванов");
            directory.get("Ахматова");
        }
    }
