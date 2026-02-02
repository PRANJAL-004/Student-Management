package service;

import model.Student;

import java.util.List;

public interface StudentService {
    void addStudent(Student student);
    Student getStudentById(int studentId);
    List<Student> getAllStudent();
    List<Student> searchStudentByName(String name);
}
