package service;
import model.Employee;
import java.util.ArrayList;
import java.util.List;

 public class EmployeeService {

    private final List<Employee> employees = new ArrayList<>();

    public boolean addEmployee(Employee employee) {

    
        
        int id = employee.getId();
        if(id <= 0) {
            throw new IllegalArgumentException("Employee ID must be greater than Zero !!");
        }

        String name = employee.getName();

        if(name == null || name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name Should not be Empty");
        }

        String department = employee.getDepartment();
        if(department == null || department.isBlank()) {
            throw new IllegalArgumentException("Department cannot be empty !");
        } 

        double salary = employee.getSalary();
        if(salary <= 0)  {
            throw new IllegalArgumentException("Salary cannot be Zero !");
        }

        String designation = employee.getDesignation();
        if(designation == null || designation.isBlank()) {
            throw new IllegalArgumentException("Designation cannot be empty !");
        }

        Employee existemp = searchEmployeeById(id);
        if(existemp != null) {
            return false;
        } else {
            employees.add(employee);
        }
        return true;

        
    }

    public List<Employee> getAllEmployees() {
        return employees;
    }

    public Employee searchEmployeeById(int id) {
        for(Employee employee : employees) {
            if(employee.getId() ==  id) {
                return employee;
            }
        }

        return null;
    }

    public boolean updateEmployee(int id, String name, String department, double salary, String designation) {
        Employee employee = searchEmployeeById(id); 
        if(employee == null) {
            return false;
        } 

        if(name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be Empty !");
        }
        if(department == null || department.isBlank()) {
            throw new IllegalArgumentException("Department cannot be empty !");
        }

        if(designation == null || designation.isBlank()) {
            throw new IllegalArgumentException("Designation cannot be empty !");
        }

        if(salary <= 0) {
            throw new IllegalArgumentException("Salary must be greater than 0 ");
        }
        employee.setName(name);
        employee.setDepartment(department);
        employee.setDesignation(designation);
        employee.setSalary(salary);

        

        return true;
    }

    public boolean deleteEmployee(int id) {
        Employee employee =  searchEmployeeById(id);
        if(employee == null) {
            return false;
        }

        employees.remove(employee);

        return true;
    }

    public List<Employee> searchByDepartment(String department) {
        List<Employee> matchingEmployees =  new ArrayList<>(); 

        for(Employee employee : employees) {
            if(employee.getDepartment().equalsIgnoreCase(department)) {
                matchingEmployees.add(employee);
            }
        }

        return matchingEmployees;
    }
}
