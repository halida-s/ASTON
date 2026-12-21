package Lesson6.Task1;

import java.util.Iterator;
import java.util.Set;

public class StudentService {
    public void removeFromCourse(Set<Student> students) {
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            Student student = iterator.next();
            if (student.getAverageGrade() < 3) {
                iterator.remove();
            }
        }
    }

    public void transferStudent(Set<Student> students) {
        for (Student student : students) {
            student.transitionToNextCourse();
        }
    }

    public void printStudents(Set<Student> students, int course) {
        for (Student student : students) {
            if (student.getCourse() == course) {
                System.out.println(student.getName());
            }
        }
    }
}