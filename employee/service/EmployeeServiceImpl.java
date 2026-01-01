package employee.service;

import java.util.List;

import employee.dao.EmployeeDao;
import employee.dao.EmployeeDaoImpl;
import employee.model.Employee;

public class EmployeeServiceImpl implements EmployeeService {
    private EmployeeDao dao=new EmployeeDaoImpl();
    private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }

    @Override
    public Employee addEmployee(int id,String name, double salary, String dept) {
        if(!isBlank(name)&& !isBlank(dept)&& salary>0){
            Employee employee =new Employee(id,name,salary,dept);
            return dao.insert(employee);
        }
        else{
            System.out.print("invalid");
        }
        // TODO:
        // 1. Validate name and dept not blank
        // 2. Validate salary > 0
        // 3. If invalid → print message and return null
        // 4. Else create new Employee(name, salary, dept)
        // 5. Call dao.insert(employee) and return the result
        return null; // change this
    }

    @Override
    public List<Employee> getAllEmployees() {
        return dao.findAll();
        // TODO: simply return dao.findAll();
       // return null; // change this
    }

    @Override
    public boolean changeSalary(int id, double newSalary) {
        if(newSalary<0){
            System.out.print("invalid");
            return false;
           

        }
        
        // TODO:
        // 1. Validate newSalary > 0
        // 2. If invalid → print message, return false
        // 3. Else call dao.updateSalary(id, newSalary) and return result
        return dao.updateSalary(id, newSalary);// change this
    }

    @Override
    public boolean removeEmployee(int id) {
        return dao.deleteById(id);
        // TODO: simply return dao.deleteById(id);
        
    }


}
