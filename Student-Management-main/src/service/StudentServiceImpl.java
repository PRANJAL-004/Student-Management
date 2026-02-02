package service;

import model.Student;

import java.util.List;
import java.util.Scanner;

public class StudentServiceImpl implements StudentService{
    Scanner sc = new Scanner(System.in);
    String name, email, id;
    @Override
    public void addStudent(Student student) {

        System.out.println("Enter  Details :");
        System.out.println("Student ID : ");
        id = sc.nextLine();
        System.out.println("Name: ");
        name = sc.nextLine();
        System.out.println("Email: ");
        email = sc.nextLine();
    }

    @Override
    public Student getStudentById(int studentId) {
        return null;
    }

    @Override
    public List<Student> getAllStudent() {
        return null;
    }

    @Override
    public List<Student> searchStudentByName(String name) {
        return null;
    }

}
