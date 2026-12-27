package model;

public class Employee {
    private final int id;
    private String name;
    private String department;
    private double salary;
    private String designation; 
    
    public Employee(int id, String name, String department, double salary,  String designation) {
        this.id = id;
        this.name = name;
        this.department =  department;
        this.salary = salary;
        this.designation = designation;
    }

    // Setters 
    public void setDesignation(String designation) {
        this.designation = designation;
    } 
    public void setSalary(double salary) {
        this.salary = salary;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public void setName(String name) {
        this.name = name;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public String getDesignation() {
        return designation;
    }

    @Override
    public String toString() {
        return "Employee ID : " + id + "\n" + "Name : " + name + "\n" +
        "Department : " + department + "\n" + "Designation : " + designation + "\n" +
        "Salary : " + salary;
        
    }
}


