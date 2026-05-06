/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ServiceLayer;

import DomainLayer.Employee;
import RepositoryLayer.Repository;
import java.util.List;

/**
 *
 * @author ADMIN
 */
public class Service {
    private Repository repository = new Repository();
    public void addEmployee(Employee employee) {
        repository.save(employee);
    }

    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    public Employee searchEmployeeById(int id) {
        return repository.findById(id);
    }
}
