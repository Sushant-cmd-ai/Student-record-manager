package main;

import java.util.ArrayList;

public class StudentManager {
    ArrayList<Student> list = new ArrayList<>();

    public void addStudent(Student s) {
        list.add(s);
    }

    public void deleteStudent(int id) {
        list.removeIf(s -> s.id == id);
    }

    public ArrayList<Student> getStudents() {
        return list;
    }
}
