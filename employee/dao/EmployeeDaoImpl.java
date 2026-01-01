package employee.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import employee.model.Employee;
import employee.util.DBConnection;

public class EmployeeDaoImpl implements EmployeeDao{
     public Employee insert(Employee e) {
        String query="insert into employee values(?,?,?,?)";
        try (Connection con=DBConnection.getConnection()) {
            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1,e.getId());
            ps.setString(2,e.getName());
            ps.setDouble(3, e.getSalary());
            ps.setString(4,e.getDepartment());
            ps.execute();
            return e;


            
        } catch (Exception ex) {
            ex.printStackTrace();
            // TODO: handle exception
        }
        // TODO:
        // 1. Write SQL: INSERT INTO employee(name, salary, department) VALUES(?, ?, ?)
        // 2. Get connection from DBConnection.getConnection()
        // 3. Create PreparedStatement (RETURN_GENERATED_KEYS)
        // 4. Set parameters from Employee object
        // 5. executeUpdate()
        // 6. Read generated key and set e.setId(...)
        // 7. Handle SQLException with try-catch
        return null; // change this
    }

    @Override
    public List<Employee> findAll() {
        String query="select * from employee";
        List<Employee>emp=new ArrayList<>();
        try(Connection con=DBConnection.getConnection()){
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery(query);
            while(rs.next()){
                Employee e=new Employee(rs.getInt("id"),rs.getString("name"),rs.getDouble("salary"),rs.getString("department"));
                emp.add(e);
                

            }
            return emp;


        }
        catch(Exception e){
            e.printStackTrace();
        }
               // TODO:
        // 1. SQL: SELECT id, name, salary, department FROM employee
        // 2. Get connection, prepare statement, executeQuery()
        // 3. Loop ResultSet, for each row create Employee object
        // 4. Add to a List<Employee> and return it
        return null; // change this
    }

    @Override
    public boolean updateSalary(int id, double newSalary) {
        String query="update employee set salary=? where id=?";
        try(Connection con=DBConnection.getConnection()){PreparedStatement ps=con.prepareStatement(query);
            ps.setDouble(1,newSalary);
            ps.setInt(2,id);
           int row= ps.executeUpdate();
            return (row>0?true:false);

        }
        catch(Exception e){
            e.printStackTrace();
        }
        // TODO:
        // 1. SQL: UPDATE employee SET salary = ? WHERE id = ?
        // 2. executeUpdate()
        // 3. return true if affected rows > 0
        return false; // change this
    }

    @Override
    public boolean deleteById(int id) {
        String query="delete from employee where id=?";
        try(Connection con=DBConnection.getConnection()){
            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1,id);
            int row=ps.executeUpdate();
            return (row>0?true:false);
        }catch(Exception e){
            e.printStackTrace();
        }

        // TODO:
        // 1. SQL: DELETE FROM employee WHERE id = ?
        // 2. executeUpdate()
        // 3. return true if affected rows > 0
        return false; // change this
    }

}
