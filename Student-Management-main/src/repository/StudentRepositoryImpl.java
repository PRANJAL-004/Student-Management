package repository;
import model.Student;

import java.util.ArrayList;
import java.util.List;

public class StudentRepositoryImpl implements StudentRepository{
    private List<Student> students = new ArrayList<>();
    @Override
    public void save(Student student) {
        students.add(student);
    }

    @Override
    public Student findById(int studentId) {
        return null;
    }

    @Override
    public List<Student> findAll() {
        return null;
    }

    @Override
    public List<Student> deleteById(int studentId) {
        return null;
    }
}
