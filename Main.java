import model.Employee;
import service.EmployeeService;
import java.util.Scanner;
import java.util.List;
import java.util.InputMismatchException;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        EmployeeService service = new EmployeeService();

        while (true) {
            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Search by Department");
            System.out.println("7. Exit");

            System.out.println("Enter your choice : ");
            try{
                int n = sc.nextInt();
                switch (n) {
                case 1:
                    System.out.println("Add Employee ID : ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter Employee Name : ");
                    String name = sc.nextLine();
                    System.out.println("Enter Department : ");
                    String department = sc.nextLine();
                    System.out.println("Enter Salary : ");
                    double salary = sc.nextDouble();
                    sc.nextLine();
                    System.out.println("Enter Designation : ");
                    String designation = sc.nextLine();

                    try {
                        Employee emp = new Employee(id, name, department, salary, designation);
                        boolean newEmp = service.addEmployee(emp);
                        if (newEmp == true) {
                            System.out.println("Employee Added Sucessfully !");
                        } else {
                            System.out.println("Employee Already Exsit !!");
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }

                    break;
                case 2:
                    System.out.println("2.View All Employees");
                    List<Employee> allEmployees = service.getAllEmployees();
                    if (allEmployees.isEmpty()) {
                        System.out.println("No Employees Found !");
                    } else {
                        for (Employee employee : allEmployees) {
                            System.out.println(employee);
                        }
                    }
                    break;
                case 3:
                    System.out.println("3. Search Employee by ID");
                    System.out.println("Enter ID");
                    id = sc.nextInt();
                    Employee searchId = service.searchEmployeeById(id);
                    if (searchId == null) {
                        System.out.println("Employee not found");
                    } else {
                        System.out.println(searchId);
                    }
                    break;
                case 4:
                    System.out.println("4. Update Employee");
                    System.out.println("Enter Employee Id :");
                    int UpdateId = sc.nextInt();
                    sc.nextLine();

                    if (service.searchEmployeeById(UpdateId) == null) {
                        System.out.println("Employee not Found !!");
                        break;
                    } else {
                        System.out.println("Enter Employee Name : ");
                        String newName = sc.nextLine();
                        System.out.println("Enter Department : ");
                        String newDepartment = sc.nextLine();
                        System.out.println("Enter Salary : ");
                        double newSalary = sc.nextDouble();
                        sc.nextLine();
                        System.out.println("Enter Designation : ");
                        String newDesignation = sc.nextLine();

                        try {
                            boolean newDetails = service.updateEmployee(UpdateId, newName, newDepartment, newSalary,
                                newDesignation);

                                if (newDetails == true) {
                            System.out.println("Employee Updated sucessfully !! ");
                        } else {
                            System.out.println("Update failed !");
                        }
                        } catch(IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }    
                    }
                    break;
                case 5:
                    System.out.println("5. Delete Employee");
                    System.out.println("Enter Id of employee to delete ");
                    id = sc.nextInt();
                    boolean isDeleted = service.deleteEmployee(id);

                    if (isDeleted == true) {
                        System.out.println("Employee deleted successfuly");
                    } else {
                        System.out.println("Employee Not found");
                    }
                    break;
                case 6:
                    System.out.println("6. Search by Department");
                    System.out.println("Enter Department of employee");
                    sc.nextLine();
                    department = sc.nextLine();
                    List<Employee> departmentEmployee = service.searchByDepartment(department);
                    if (departmentEmployee.isEmpty()) {
                        System.out.println("No Employees Found");
                    }

                    for (Employee departmentEmployees : departmentEmployee) {
                        System.out.println(departmentEmployees);
                    }

                    break;
                case 7:
                    System.out.println("7. Exit");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            } catch(InputMismatchException e) {
                System.out.println("Invalid input! Please enter a valid number.");
                sc.nextLine();
                continue;
            }
        }
    }
}
