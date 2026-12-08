package service;

import dao.EmployeeDAO;
import model.Employee;
import java.util.List;
public class EmployeeService {

    private EmployeeDAO employeeDAO;

    public EmployeeService() {
        employeeDAO = new EmployeeDAO();
    }

    // CREATE
    public boolean addEmployee(Employee employee) {

        // Check employee object
        if (employee == null) {
            System.out.println("Employee cannot be null.");
            return false;
        }

        // Check first name
        if (employee.getFirstName() == null ||
                employee.getFirstName().trim().isEmpty()) {

            System.out.println("First name is required.");
            return false;
        }

        // Check email
        if (employee.getEmail() == null ||
                employee.getEmail().trim().isEmpty()) {

            System.out.println("Email is required.");
            return false;
        }

        // Basic email validation
        if (!employee.getEmail().contains("@")) {

            System.out.println("Invalid email.");
            return false;
        }

        // Check joining date
        if (employee.getJoiningDate() == null ||
                employee.getJoiningDate().trim().isEmpty()) {

            System.out.println("Joining date is required.");
            return false;
        }

        // If validation passes, call DAO
        return employeeDAO.addEmployee(employee);
    }
    // READ - By ID
    public Employee getEmployeeById(int employeeId) {
        return employeeDAO.getEmployeeById(employeeId);
    }

    // READ - By Email
    public Employee getEmployeeByEmail(String email) {
        return employeeDAO.getEmployeeByEmail(email);
    }

    // UPDATE
    public boolean updateEmployee(Employee employee) {

        if (employee == null) {
            System.out.println("Employee cannot be null.");
            return false;
        }

        if (employee.getEmployeeId() <= 0) {
            System.out.println("Invalid employee ID.");
            return false;
        }

        if (employee.getFirstName() == null ||
                employee.getFirstName().trim().isEmpty()) {

            System.out.println("First name is required.");
            return false;
        }

        if (employee.getEmail() == null ||
                employee.getEmail().trim().isEmpty()) {

            System.out.println("Email is required.");
            return false;
        }

        if (!employee.getEmail().contains("@")) {

            System.out.println("Invalid email.");
            return false;
        }

        return employeeDAO.updateEmployee(employee);
    }

    // DELETE
    public boolean deleteEmployee(int employeeId) {
        return employeeDAO.deleteEmployee(employeeId);
    }

    // READ - All Employees
    public List<Employee> getAllEmployees() {

        return employeeDAO.getAllEmployees();
    }
    public int getEmployeeCount() {

        return employeeDAO.getEmployeeCount();
    }
}