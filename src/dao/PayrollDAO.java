package dao;

import model.Payroll;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PayrollDAO {

    // =========================================================
    // 1. Get current payroll total
    // Used by Dashboard
    // =========================================================

    public double getCurrentPayroll() {

        String sql =
                "SELECT COALESCE(SUM(net_salary), 0) " +
                        "FROM payroll " +
                        "WHERE payroll_month = (" +
                        "SELECT MAX(payroll_month) FROM payroll" +
                        ")";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet resultSet =
                     statement.executeQuery()) {

            if (resultSet.next()) {
                return resultSet.getDouble(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }


    // =========================================================
    // 2. Add payroll
    // =========================================================

    public boolean addPayroll(Payroll payroll) {

        String sql = """
                INSERT INTO payroll
                (
                    employee_id,
                    payroll_month,
                    working_days,
                    present_days,
                    gross_salary,
                    total_deduction,
                    net_salary,
                    payment_status,
                    processed_date
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(
                    1,
                    payroll.getEmployeeId()
            );

            statement.setDate(
                    2,
                    Date.valueOf(
                            payroll.getPayrollMonth()
                    )
            );

            statement.setInt(
                    3,
                    payroll.getWorkingDays()
            );

            statement.setInt(
                    4,
                    payroll.getPresentDays()
            );

            statement.setDouble(
                    5,
                    payroll.getGrossSalary()
            );

            statement.setDouble(
                    6,
                    payroll.getTotalDeduction()
            );

            statement.setDouble(
                    7,
                    payroll.getNetSalary()
            );

            statement.setString(
                    8,
                    payroll.getPaymentStatus()
            );

            if (payroll.getProcessedDate() == null ||
                    payroll.getProcessedDate().trim().isEmpty()) {

                statement.setNull(
                        9,
                        Types.DATE
                );

            } else {

                statement.setDate(
                        9,
                        Date.valueOf(
                                payroll.getProcessedDate()
                        )
                );
            }

            return statement.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }


    // =========================================================
    // 3. Get all payroll records
    // =========================================================

    public List<Payroll> getAllPayrolls() {

        List<Payroll> payrollList =
                new ArrayList<>();

        String sql = """
                SELECT
                    p.payroll_id,
                    p.employee_id,
                    CONCAT(e.first_name, ' ', e.last_name)
                        AS employee_name,
                    p.payroll_month,
                    p.working_days,
                    p.present_days,
                    p.gross_salary,
                    p.total_deduction,
                    p.net_salary,
                    p.payment_status,
                    p.processed_date
                FROM payroll p
                JOIN employees e
                    ON p.employee_id = e.employee_id
                ORDER BY p.payroll_month DESC
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet resultSet =
                     statement.executeQuery()) {

            while (resultSet.next()) {

                Payroll payroll =
                        mapPayroll(resultSet);

                payrollList.add(payroll);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return payrollList;
    }
    public List<Payroll> searchPayrolls(
            int employeeId,
            String month,
            String status) {

        List<Payroll> payrollList = new ArrayList<>();

        StringBuilder sql = new StringBuilder("""
            SELECT
                p.payroll_id,
                p.employee_id,
                CONCAT(e.first_name, ' ', e.last_name) AS employee_name,
                p.payroll_month,
                p.working_days,
                p.present_days,
                p.gross_salary,
                p.total_deduction,
                p.net_salary,
                p.payment_status,
                p.processed_date
            FROM payroll p
            JOIN employees e
                ON p.employee_id = e.employee_id
            WHERE 1 = 1
            """);

        List<Object> parameters = new ArrayList<>();

        // Employee filter
        if (employeeId > 0) {

            sql.append(" AND p.employee_id = ? ");
            parameters.add(employeeId);
        }

        // Month filter
        if (month != null
                && !month.trim().isEmpty()) {

            sql.append("""
                AND p.payroll_month >= ?
                AND p.payroll_month < ?
                """);

            java.time.LocalDate startDate =
                    java.time.LocalDate.parse(
                            month + "-01"
                    );

            java.time.LocalDate endDate =
                    startDate.plusMonths(1);

            parameters.add(
                    java.sql.Date.valueOf(startDate)
            );

            parameters.add(
                    java.sql.Date.valueOf(endDate)
            );
        }

        // Status filter
        if (status != null
                && !status.trim().isEmpty()
                && !status.equalsIgnoreCase("All Status")) {

            sql.append(
                    " AND p.payment_status = ? "
            );

            parameters.add(status);
        }

        sql.append(
                " ORDER BY p.payroll_month DESC, p.payroll_id DESC"
        );

        try (
                Connection connection =
                        DBConnection.getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(
                                sql.toString()
                        )
        ) {

            // Set dynamic parameters
            for (int i = 0; i < parameters.size(); i++) {

                statement.setObject(
                        i + 1,
                        parameters.get(i)
                );
            }

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                while (resultSet.next()) {

                    Payroll payroll =
                            new Payroll();

                    payroll.setPayrollId(
                            resultSet.getInt(
                                    "payroll_id"
                            )
                    );

                    payroll.setEmployeeId(
                            resultSet.getInt(
                                    "employee_id"
                            )
                    );

                    payroll.setEmployeeName(
                            resultSet.getString(
                                    "employee_name"
                            )
                    );

                    payroll.setPayrollMonth(
                            resultSet.getString(
                                    "payroll_month"
                            )
                    );

                    payroll.setWorkingDays(
                            resultSet.getInt(
                                    "working_days"
                            )
                    );

                    payroll.setPresentDays(
                            resultSet.getInt(
                                    "present_days"
                            )
                    );

                    payroll.setGrossSalary(
                            resultSet.getDouble(
                                    "gross_salary"
                            )
                    );

                    payroll.setTotalDeduction(
                            resultSet.getDouble(
                                    "total_deduction"
                            )
                    );

                    payroll.setNetSalary(
                            resultSet.getDouble(
                                    "net_salary"
                            )
                    );

                    payroll.setPaymentStatus(
                            resultSet.getString(
                                    "payment_status"
                            )
                    );

                    payroll.setProcessedDate(
                            resultSet.getString(
                                    "processed_date"
                            )
                    );

                    payrollList.add(payroll);
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return payrollList;
    }

    // =========================================================
    // 4. Get payroll by ID
    // =========================================================

    public Payroll getPayrollById(int payrollId) {

        String sql = """
                SELECT
                    p.payroll_id,
                    p.employee_id,
                    CONCAT(e.first_name, ' ', e.last_name)
                        AS employee_name,
                    p.payroll_month,
                    p.working_days,
                    p.present_days,
                    p.gross_salary,
                    p.total_deduction,
                    p.net_salary,
                    p.payment_status,
                    p.processed_date
                FROM payroll p
                JOIN employees e
                    ON p.employee_id = e.employee_id
                WHERE p.payroll_id = ?
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, payrollId);

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                if (resultSet.next()) {
                    return mapPayroll(resultSet);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }


    // =========================================================
    // 5. Get payroll history for an employee
    // =========================================================

    public List<Payroll> getPayrollsByEmployeeId(
            int employeeId) {

        List<Payroll> payrollList =
                new ArrayList<>();

        String sql = """
                SELECT
                    p.payroll_id,
                    p.employee_id,
                    CONCAT(e.first_name, ' ', e.last_name)
                        AS employee_name,
                    p.payroll_month,
                    p.working_days,
                    p.present_days,
                    p.gross_salary,
                    p.total_deduction,
                    p.net_salary,
                    p.payment_status,
                    p.processed_date
                FROM payroll p
                JOIN employees e
                    ON p.employee_id = e.employee_id
                WHERE p.employee_id = ?
                ORDER BY p.payroll_month DESC
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, employeeId);

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                while (resultSet.next()) {

                    Payroll payroll =
                            mapPayroll(resultSet);

                    payrollList.add(payroll);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return payrollList;
    }


    // =========================================================
    // 6. Update payroll
    // =========================================================

    public boolean updatePayroll(Payroll payroll) {

        String sql = """
                UPDATE payroll
                SET
                    employee_id = ?,
                    payroll_month = ?,
                    working_days = ?,
                    present_days = ?,
                    gross_salary = ?,
                    total_deduction = ?,
                    net_salary = ?,
                    payment_status = ?,
                    processed_date = ?
                WHERE payroll_id = ?
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(
                    1,
                    payroll.getEmployeeId()
            );

            statement.setDate(
                    2,
                    Date.valueOf(
                            payroll.getPayrollMonth()
                    )
            );

            statement.setInt(
                    3,
                    payroll.getWorkingDays()
            );

            statement.setInt(
                    4,
                    payroll.getPresentDays()
            );

            statement.setDouble(
                    5,
                    payroll.getGrossSalary()
            );

            statement.setDouble(
                    6,
                    payroll.getTotalDeduction()
            );

            statement.setDouble(
                    7,
                    payroll.getNetSalary()
            );

            statement.setString(
                    8,
                    payroll.getPaymentStatus()
            );

            if (payroll.getProcessedDate() == null ||
                    payroll.getProcessedDate().trim().isEmpty()) {

                statement.setNull(
                        9,
                        Types.DATE
                );

            } else {

                statement.setDate(
                        9,
                        Date.valueOf(
                                payroll.getProcessedDate()
                        )
                );
            }

            statement.setInt(
                    10,
                    payroll.getPayrollId()
            );

            return statement.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }


    // =========================================================
    // 7. Delete payroll
    // =========================================================

    public boolean deletePayroll(int payrollId) {

        String sql = """
                DELETE FROM payroll
                WHERE payroll_id = ?
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, payrollId);

            return statement.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }


    // =========================================================
    // 8. Update payment status
    // =========================================================

    public boolean updatePaymentStatus(
            int payrollId,
            String paymentStatus) {

        String sql = """
                UPDATE payroll
                SET
                    payment_status = ?,
                    processed_date = ?
                WHERE payroll_id = ?
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(
                    1,
                    paymentStatus
            );

            if ("PAID".equalsIgnoreCase(paymentStatus)) {

                statement.setDate(
                        2,
                        Date.valueOf(
                                java.time.LocalDate.now()
                        )
                );

            } else {

                statement.setNull(
                        2,
                        Types.DATE
                );
            }

            statement.setInt(
                    3,
                    payrollId
            );

            return statement.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }


    // =========================================================
    // 9. Check duplicate payroll
    // =========================================================

    public boolean payrollExists(int employeeId, String payrollMonth) {

        String sql = """
            SELECT COUNT(*)
            FROM payroll
            WHERE employee_id = ?
              AND payroll_month >= ?
              AND payroll_month < ?
            """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            java.time.LocalDate startDate =
                    java.time.LocalDate.parse(payrollMonth + "-01");

            java.time.LocalDate endDate =
                    startDate.plusMonths(1);

            statement.setInt(1, employeeId);
            statement.setDate(2, java.sql.Date.valueOf(startDate));
            statement.setDate(3, java.sql.Date.valueOf(endDate));

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    return resultSet.getInt(1) > 0;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // =========================================================
    // 10. Convert ResultSet → Payroll object
    // =========================================================

    private Payroll mapPayroll(
            ResultSet resultSet) throws Exception {

        Payroll payroll = new Payroll();

        payroll.setPayrollId(
                resultSet.getInt("payroll_id")
        );

        payroll.setEmployeeId(
                resultSet.getInt("employee_id")
        );

        payroll.setEmployeeName(
                resultSet.getString("employee_name")
        );

        Date payrollDate =
                resultSet.getDate("payroll_month");

        if (payrollDate != null) {

            payroll.setPayrollMonth(
                    payrollDate
                            .toLocalDate()
                            .toString()
            );
        }

        payroll.setWorkingDays(
                resultSet.getInt("working_days")
        );

        payroll.setPresentDays(
                resultSet.getInt("present_days")
        );

        payroll.setGrossSalary(
                resultSet.getDouble("gross_salary")
        );

        payroll.setTotalDeduction(
                resultSet.getDouble("total_deduction")
        );

        payroll.setNetSalary(
                resultSet.getDouble("net_salary")
        );

        payroll.setPaymentStatus(
                resultSet.getString("payment_status")
        );

        Date processedDate =
                resultSet.getDate("processed_date");

        if (processedDate != null) {

            payroll.setProcessedDate(
                    processedDate
                            .toLocalDate()
                            .toString()
            );
        }

        return payroll;
    }
}