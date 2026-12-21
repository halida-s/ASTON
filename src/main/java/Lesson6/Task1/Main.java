package Lesson6.Task1;

import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<Student> students = new HashSet<>();
        students.add(new Student("Николай", "210-Б", 3, new int[]{1, 2, 4, 5, 4}));
        students.add(new Student("Аврора", "516-A", 4, new int[]{3, 2, 4, 4, 5}));
        students.add(new Student("Олег", "401-Б", 1, new int[]{2, 2, 3, 5, 4}));
        students.add(new Student("Евгений", "311-И", 2, new int[]{3, 2, 1, 1, 2}));
        students.add(new Student("Маргарита", "9-БФА", 4, new int[]{5, 5, 4, 5, 4}));
        students.add(new Student("Ксения", "204-П", 3, new int[]{3, 2, 4, 5, 4}));

        StudentService studentService = new StudentService();

        studentService.removeFromCourse(students);
        studentService.transferStudent(students);
        System.out.println("Студенты 4 курса: ");
        studentService.printStudents(students, 4);
    }
}

