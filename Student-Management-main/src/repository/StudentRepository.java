package repository;

import model.Student;
import java.util.List;
public interface StudentRepository {
    void save(Student student);
    Student findById(int studentId);
    List<Student> findAll();
    List<Student> deleteById(int studentId);
}
