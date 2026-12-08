package dao;

import model.Department;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DepartmentDAO {

    // ==========================================
    // ADD DEPARTMENT
    // ==========================================

    public boolean addDepartment(Department department) {

        String sql =
                "INSERT INTO departments (department_name) " +
                        "VALUES (?)";

        try (Connection connection =
                     DBConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(
                    1,
                    department.getDepartmentName()
            );

            int rows =
                    statement.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }


    // ==========================================
    // GET ALL DEPARTMENTS
    // ==========================================

    public List<Department> getAllDepartments() {

        List<Department> departments =
                new ArrayList<>();

        String sql =
                "SELECT * FROM departments";

        try (Connection connection =
                     DBConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql);

             ResultSet resultSet =
                     statement.executeQuery()) {

            while (resultSet.next()) {

                Department department =
                        new Department();

                department.setDepartmentId(
                        resultSet.getInt(
                                "department_id"
                        )
                );

                department.setDepartmentName(
                        resultSet.getString(
                                "department_name"
                        )
                );

                departments.add(department);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return departments;
    }


    // ==========================================
    // GET DEPARTMENT BY ID
    // ==========================================

    public Department getDepartmentById(
            int departmentId) {

        String sql =
                "SELECT * FROM departments " +
                        "WHERE department_id = ?";

        try (Connection connection =
                     DBConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, departmentId);

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                if (resultSet.next()) {

                    Department department =
                            new Department();

                    department.setDepartmentId(
                            resultSet.getInt(
                                    "department_id"
                            )
                    );

                    department.setDepartmentName(
                            resultSet.getString(
                                    "department_name"
                            )
                    );

                    return department;
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }


    // ==========================================
    // UPDATE DEPARTMENT
    // ==========================================

    public boolean updateDepartment(
            Department department) {

        String sql =
                "UPDATE departments " +
                        "SET department_name = ? " +
                        "WHERE department_id = ?";

        try (Connection connection =
                     DBConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(
                    1,
                    department.getDepartmentName()
            );

            statement.setInt(
                    2,
                    department.getDepartmentId()
            );

            int rows =
                    statement.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }


    // ==========================================
    // DELETE DEPARTMENT
    // ==========================================

    public boolean deleteDepartment(
            int departmentId) {

        String sql =
                "DELETE FROM departments " +
                        "WHERE department_id = ?";

        try (Connection connection =
                     DBConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, departmentId);

            int rows =
                    statement.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }
}