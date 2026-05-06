/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ServiceLayer;

import DomainLayer.Student;
import RepositoryLayer.Repository;
import java.util.List;

/**
 *
 * @author ADMIN
 */
public class Service {
    private Repository repository = new Repository();

    public void addStudent(Student student) {
        repository.save(student);
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student searchStudentById(int id) {
        return repository.findById(id);
    }
}
