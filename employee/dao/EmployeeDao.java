package employee.dao;

import java.util.List;

import employee.model.Employee;

public interface EmployeeDao {
     Employee insert(Employee e);

    List<Employee> findAll();

    boolean updateSalary(int id, double newSalary);

    boolean deleteById(int id);

}
