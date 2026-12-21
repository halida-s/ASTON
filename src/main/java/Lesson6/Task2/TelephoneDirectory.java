package Lesson6.Task2;

import java.util.ArrayList;
import java.util.HashMap;

public class TelephoneDirectory {
    private HashMap<String, ArrayList<String>> phoneDirectory;

    public TelephoneDirectory() {
        this.phoneDirectory = new HashMap<>();
    }

    public void add (String lastName, String phoneNumber){
        if(phoneDirectory.containsKey(lastName)){
            phoneDirectory.get(lastName).add(phoneNumber);
        } else {
            ArrayList<String> numbers = new ArrayList<>();
            numbers.add(phoneNumber);
            phoneDirectory.put(lastName, numbers);
        }
    }

    public void get (String lastName) {
        if (phoneDirectory.containsKey(lastName)){
            for (String number : phoneDirectory.get(lastName)){
                System.out.println("Номер телефона пользователя " + lastName + ": " + number);
            }
        } else {
            System.out.println("Пользователя нет в справочнике!");
        }
    }
}

