package dao;

import model.Salary;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SalaryDAO {

    // ==========================================
    // ADD SALARY
    // ==========================================

    public boolean addSalary(Salary salary) {

        String sql = """
                INSERT INTO salary (
                    employee_id,
                    basic_salary,
                    hra,
                    allowances,
                    bonus,
                    pf,
                    tax,
                    other_deductions,
                    effective_from
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection connection =
                     DBConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(
                    1,
                    salary.getEmployeeId()
            );

            statement.setDouble(
                    2,
                    salary.getBasicSalary()
            );

            statement.setDouble(
                    3,
                    salary.getHra()
            );

            statement.setDouble(
                    4,
                    salary.getAllowances()
            );

            statement.setDouble(
                    5,
                    salary.getBonus()
            );

            statement.setDouble(
                    6,
                    salary.getPf()
            );

            statement.setDouble(
                    7,
                    salary.getTax()
            );

            statement.setDouble(
                    8,
                    salary.getOtherDeductions()
            );

            statement.setDate(
                    9,
                    Date.valueOf(
                            salary.getEffectiveFrom()
                    )
            );

            return statement.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }


    // ==========================================
    // GET ALL SALARIES
    // ==========================================

    public List<Salary> getAllSalaries() {

        List<Salary> salaryList =
                new ArrayList<>();

        String sql = """
                SELECT
                    s.salary_id,
                    s.employee_id,
                    CONCAT(
                        e.first_name,
                        ' ',
                        e.last_name
                    ) AS employee_name,
                    s.basic_salary,
                    s.hra,
                    s.allowances,
                    s.bonus,
                    s.pf,
                    s.tax,
                    s.other_deductions,
                    s.effective_from
                FROM salary s
                JOIN employees e
                    ON s.employee_id = e.employee_id
                ORDER BY s.effective_from DESC
                """;

        try (Connection connection =
                     DBConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql);

             ResultSet resultSet =
                     statement.executeQuery()) {

            while (resultSet.next()) {

                Salary salary =
                        new Salary();

                salary.setSalaryId(
                        resultSet.getInt("salary_id")
                );

                salary.setEmployeeId(
                        resultSet.getInt("employee_id")
                );

                salary.setEmployeeName(
                        resultSet.getString("employee_name")
                );

                salary.setBasicSalary(
                        resultSet.getDouble("basic_salary")
                );

                salary.setHra(
                        resultSet.getDouble("hra")
                );

                salary.setAllowances(
                        resultSet.getDouble("allowances")
                );

                salary.setBonus(
                        resultSet.getDouble("bonus")
                );

                salary.setPf(
                        resultSet.getDouble("pf")
                );

                salary.setTax(
                        resultSet.getDouble("tax")
                );

                salary.setOtherDeductions(
                        resultSet.getDouble(
                                "other_deductions"
                        )
                );

                salary.setEffectiveFrom(
                        resultSet.getString(
                                "effective_from"
                        )
                );

                salaryList.add(salary);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return salaryList;
    }


    // ==========================================
    // GET SALARY BY ID
    // ==========================================

    public Salary getSalaryById(int salaryId) {

        String sql = """
                SELECT
                    s.salary_id,
                    s.employee_id,
                    CONCAT(
                        e.first_name,
                        ' ',
                        e.last_name
                    ) AS employee_name,
                    s.basic_salary,
                    s.hra,
                    s.allowances,
                    s.bonus,
                    s.pf,
                    s.tax,
                    s.other_deductions,
                    s.effective_from
                FROM salary s
                JOIN employees e
                    ON s.employee_id = e.employee_id
                WHERE s.salary_id = ?
                """;

        try (Connection connection =
                     DBConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, salaryId);

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                if (resultSet.next()) {

                    Salary salary =
                            new Salary();

                    salary.setSalaryId(
                            resultSet.getInt("salary_id")
                    );

                    salary.setEmployeeId(
                            resultSet.getInt("employee_id")
                    );

                    salary.setEmployeeName(
                            resultSet.getString(
                                    "employee_name"
                            )
                    );

                    salary.setBasicSalary(
                            resultSet.getDouble(
                                    "basic_salary"
                            )
                    );

                    salary.setHra(
                            resultSet.getDouble("hra")
                    );

                    salary.setAllowances(
                            resultSet.getDouble(
                                    "allowances"
                            )
                    );

                    salary.setBonus(
                            resultSet.getDouble("bonus")
                    );

                    salary.setPf(
                            resultSet.getDouble("pf")
                    );

                    salary.setTax(
                            resultSet.getDouble("tax")
                    );

                    salary.setOtherDeductions(
                            resultSet.getDouble(
                                    "other_deductions"
                            )
                    );

                    salary.setEffectiveFrom(
                            resultSet.getString(
                                    "effective_from"
                            )
                    );

                    return salary;
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }


    // ==========================================
    // GET SALARY BY EMPLOYEE
    // ==========================================

    public List<Salary> getSalariesByEmployeeId(
            int employeeId) {

        List<Salary> salaryList =
                new ArrayList<>();

        String sql = """
                SELECT
                    s.salary_id,
                    s.employee_id,
                    CONCAT(
                        e.first_name,
                        ' ',
                        e.last_name
                    ) AS employee_name,
                    s.basic_salary,
                    s.hra,
                    s.allowances,
                    s.bonus,
                    s.pf,
                    s.tax,
                    s.other_deductions,
                    s.effective_from
                FROM salary s
                JOIN employees e
                    ON s.employee_id = e.employee_id
                WHERE s.employee_id = ?
                ORDER BY s.effective_from DESC
                """;

        try (Connection connection =
                     DBConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, employeeId);

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                while (resultSet.next()) {

                    Salary salary =
                            new Salary();

                    salary.setSalaryId(
                            resultSet.getInt("salary_id")
                    );

                    salary.setEmployeeId(
                            resultSet.getInt("employee_id")
                    );

                    salary.setEmployeeName(
                            resultSet.getString(
                                    "employee_name"
                            )
                    );

                    salary.setBasicSalary(
                            resultSet.getDouble(
                                    "basic_salary"
                            )
                    );

                    salary.setHra(
                            resultSet.getDouble("hra")
                    );

                    salary.setAllowances(
                            resultSet.getDouble(
                                    "allowances"
                            )
                    );

                    salary.setBonus(
                            resultSet.getDouble("bonus")
                    );

                    salary.setPf(
                            resultSet.getDouble("pf")
                    );

                    salary.setTax(
                            resultSet.getDouble("tax")
                    );

                    salary.setOtherDeductions(
                            resultSet.getDouble(
                                    "other_deductions"
                            )
                    );

                    salary.setEffectiveFrom(
                            resultSet.getString(
                                    "effective_from"
                            )
                    );

                    salaryList.add(salary);
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return salaryList;
    }


    // ==========================================
    // UPDATE SALARY
    // ==========================================

    public boolean updateSalary(Salary salary) {

        String sql = """
                UPDATE salary
                SET
                    employee_id = ?,
                    basic_salary = ?,
                    hra = ?,
                    allowances = ?,
                    bonus = ?,
                    pf = ?,
                    tax = ?,
                    other_deductions = ?,
                    effective_from = ?
                WHERE salary_id = ?
                """;

        try (Connection connection =
                     DBConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(
                    1,
                    salary.getEmployeeId()
            );

            statement.setDouble(
                    2,
                    salary.getBasicSalary()
            );

            statement.setDouble(
                    3,
                    salary.getHra()
            );

            statement.setDouble(
                    4,
                    salary.getAllowances()
            );

            statement.setDouble(
                    5,
                    salary.getBonus()
            );

            statement.setDouble(
                    6,
                    salary.getPf()
            );

            statement.setDouble(
                    7,
                    salary.getTax()
            );

            statement.setDouble(
                    8,
                    salary.getOtherDeductions()
            );

            statement.setDate(
                    9,
                    Date.valueOf(
                            salary.getEffectiveFrom()
                    )
            );

            statement.setInt(
                    10,
                    salary.getSalaryId()
            );

            return statement.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }


    // ==========================================
    // DELETE SALARY
    // ==========================================

    public boolean deleteSalary(int salaryId) {

        String sql =
                "DELETE FROM salary WHERE salary_id = ?";

        try (Connection connection =
                     DBConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, salaryId);

            return statement.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
}