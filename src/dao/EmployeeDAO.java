package dao;

import model.Employee;
import util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
public class EmployeeDAO {

    public boolean addEmployee(Employee employee) {

        String sql = "INSERT INTO employees " +
                "(first_name, last_name, email, phone, address, gender, " +
                "date_of_birth, joining_date, designation, department_id) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection connection = DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setString(1, employee.getFirstName());
            statement.setString(2, employee.getLastName());
            statement.setString(3, employee.getEmail());
            statement.setString(4, employee.getPhone());
            statement.setString(5, employee.getAddress());
            statement.setString(6, employee.getGender());
            statement.setString(7, employee.getDateOfBirth());
            statement.setString(8, employee.getJoiningDate());
            statement.setString(9, employee.getDesignation());
            statement.setInt(10, employee.getDepartmentId());

            int rows = statement.executeUpdate();


            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public List<Employee> getAllEmployees() {

        List<Employee> employees =
                new ArrayList<>();

        String sql = "SELECT * FROM employees";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet resultSet =
                     statement.executeQuery()) {

            while (resultSet.next()) {

                Employee employee =
                        new Employee();

                employee.setEmployeeId(
                        resultSet.getInt("employee_id")
                );

                employee.setFirstName(
                        resultSet.getString("first_name")
                );

                employee.setLastName(
                        resultSet.getString("last_name")
                );

                employee.setEmail(
                        resultSet.getString("email")
                );

                employee.setPhone(
                        resultSet.getString("phone")
                );

                employee.setAddress(
                        resultSet.getString("address")
                );

                employee.setGender(
                        resultSet.getString("gender")
                );

                employee.setDateOfBirth(
                        resultSet.getString("date_of_birth")
                );

                employee.setJoiningDate(
                        resultSet.getString("joining_date")
                );

                employee.setDesignation(
                        resultSet.getString("designation")
                );

                employee.setDepartmentId(
                        resultSet.getInt("department_id")
                );

                employee.setStatus(
                        resultSet.getString("status")
                );

                employees.add(employee);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return employees;
    }
    public boolean updateEmployee(Employee employee) {

        String sql = "UPDATE employees SET " +
                "first_name = ?, " +
                "last_name = ?, " +
                "email = ?, " +
                "phone = ?, " +
                "address = ?, " +
                "gender = ?, " +
                "date_of_birth = ?, " +
                "joining_date = ?, " +
                "designation = ?, " +
                "department_id = ?, " +
                "status = ? " +
                "WHERE employee_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, employee.getFirstName());
            statement.setString(2, employee.getLastName());
            statement.setString(3, employee.getEmail());
            statement.setString(4, employee.getPhone());
            statement.setString(5, employee.getAddress());
            statement.setString(6, employee.getGender());
            statement.setString(7, employee.getDateOfBirth());
            statement.setString(8, employee.getJoiningDate());
            statement.setString(9, employee.getDesignation());
            statement.setInt(10, employee.getDepartmentId());
            statement.setString(11, employee.getStatus());

            statement.setInt(12, employee.getEmployeeId());

            int rows = statement.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public boolean deleteEmployee(int employeeId) {

        String sql = "DELETE FROM employees WHERE employee_id = ?";

        try {
            Connection connection = DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setInt(1, employeeId);

            int rows = statement.executeUpdate();


            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public Employee getEmployeeById(int employeeId) {

        String sql = "SELECT * FROM employees WHERE employee_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, employeeId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    Employee employee = new Employee();

                    employee.setEmployeeId(
                            resultSet.getInt("employee_id"));

                    employee.setFirstName(
                            resultSet.getString("first_name"));

                    employee.setLastName(
                            resultSet.getString("last_name"));

                    employee.setEmail(
                            resultSet.getString("email"));

                    employee.setPhone(
                            resultSet.getString("phone"));

                    employee.setAddress(
                            resultSet.getString("address"));

                    employee.setGender(
                            resultSet.getString("gender"));

                    employee.setDateOfBirth(
                            resultSet.getString("date_of_birth"));

                    employee.setJoiningDate(
                            resultSet.getString("joining_date"));

                    employee.setDesignation(
                            resultSet.getString("designation"));

                    employee.setDepartmentId(
                            resultSet.getInt("department_id"));

                    employee.setStatus(
                            resultSet.getString("status"));

                    return employee;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
    public Employee getEmployeeByEmail(String email) {

        String sql = "SELECT * FROM employees WHERE email = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, email);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    Employee employee = new Employee();

                    employee.setEmployeeId(
                            resultSet.getInt("employee_id"));

                    employee.setFirstName(
                            resultSet.getString("first_name"));

                    employee.setLastName(
                            resultSet.getString("last_name"));

                    employee.setEmail(
                            resultSet.getString("email"));

                    employee.setPhone(
                            resultSet.getString("phone"));

                    employee.setAddress(
                            resultSet.getString("address"));

                    employee.setGender(
                            resultSet.getString("gender"));

                    employee.setDateOfBirth(
                            resultSet.getString("date_of_birth"));

                    employee.setJoiningDate(
                            resultSet.getString("joining_date"));

                    employee.setDesignation(
                            resultSet.getString("designation"));

                    employee.setDepartmentId(
                            resultSet.getInt("department_id"));

                    employee.setStatus(
                            resultSet.getString("status"));

                    return employee;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
    public int getEmployeeCount() {

        String sql = "SELECT COUNT(*) FROM employees";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet resultSet =
                     statement.executeQuery()) {

            if (resultSet.next()) {
                return resultSet.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

}