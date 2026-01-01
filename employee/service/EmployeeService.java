package employee.service;

import java.util.List;

import employee.model.Employee;

public interface EmployeeService {
    Employee addEmployee(int id,String name, double salary, String dept);

    List<Employee> getAllEmployees();

    boolean changeSalary(int id, double newSalary);

    boolean removeEmployee(int id);
}
