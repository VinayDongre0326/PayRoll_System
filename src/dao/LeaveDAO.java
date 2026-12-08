package dao;

import model.Leave;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class LeaveDAO {

    // ==========================================
    // GET PENDING LEAVE COUNT
    // ==========================================

    public int getPendingLeaveCount() {

        String sql =
                "SELECT COUNT(*) FROM leaves " +
                        "WHERE status = 'PENDING'";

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


    // ==========================================
    // ADD LEAVE
    // ==========================================

    public boolean addLeave(Leave leave) {

        String sql =
                "INSERT INTO leaves " +
                        "(employee_id, leave_type, start_date, end_date, reason, status) " +
                        "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, leave.getEmployeeId());
            statement.setString(2, leave.getLeaveType());
            statement.setString(3, leave.getStartDate());
            statement.setString(4, leave.getEndDate());
            statement.setString(5, leave.getReason());
            statement.setString(6, leave.getStatus());

            return statement.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    // ==========================================
    // GET ALL LEAVES
    // ==========================================

    public List<Leave> getAllLeaves() {

        List<Leave> list = new ArrayList<>();

        String sql =
                "SELECT " +
                        "l.leave_id, " +
                        "l.employee_id, " +
                        "CONCAT(e.first_name, ' ', e.last_name) AS employee_name, " +
                        "l.leave_type, " +
                        "l.start_date, " +
                        "l.end_date, " +
                        "l.reason, " +
                        "l.status " +
                        "FROM leaves l " +
                        "JOIN employees e " +
                        "ON l.employee_id = e.employee_id " +
                        "ORDER BY l.start_date DESC";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet resultSet =
                     statement.executeQuery()) {

            while (resultSet.next()) {

                Leave leave = new Leave();

                leave.setLeaveId(
                        resultSet.getInt("leave_id")
                );

                leave.setEmployeeId(
                        resultSet.getInt("employee_id")
                );

                leave.setEmployeeName(
                        resultSet.getString("employee_name")
                );

                leave.setLeaveType(
                        resultSet.getString("leave_type")
                );

                leave.setStartDate(
                        resultSet.getString("start_date")
                );

                leave.setEndDate(
                        resultSet.getString("end_date")
                );

                leave.setReason(
                        resultSet.getString("reason")
                );

                leave.setStatus(
                        resultSet.getString("status")
                );

                list.add(leave);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }


    // ==========================================
    // UPDATE LEAVE STATUS
    // ==========================================

    public boolean updateLeaveStatus(
            int leaveId,
            String status) {

        String sql =
                "UPDATE leaves " +
                        "SET status = ? " +
                        "WHERE leave_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, status);
            statement.setInt(2, leaveId);

            return statement.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public List<Leave> getLeavesByEmployeeId(int employeeId) {

        List<Leave> list = new ArrayList<>();

        String sql = """
            SELECT
                l.leave_id,
                l.employee_id,
                CONCAT(e.first_name, ' ', e.last_name) AS employee_name,
                l.leave_type,
                l.start_date,
                l.end_date,
                l.reason,
                l.status
            FROM leaves l
            JOIN employees e
                ON l.employee_id = e.employee_id
            WHERE l.employee_id = ?
            ORDER BY l.start_date DESC
            """;

        try (
                Connection c = DBConnection.getConnection();
                PreparedStatement s = c.prepareStatement(sql)
        ) {

            s.setInt(1, employeeId);

            try (ResultSet r = s.executeQuery()) {

                while (r.next()) {

                    Leave leave = new Leave();

                    leave.setLeaveId(
                            r.getInt("leave_id")
                    );

                    leave.setEmployeeId(
                            r.getInt("employee_id")
                    );

                    leave.setEmployeeName(
                            r.getString("employee_name")
                    );

                    leave.setLeaveType(
                            r.getString("leave_type")
                    );

                    leave.setStartDate(
                            r.getString("start_date")
                    );

                    leave.setEndDate(
                            r.getString("end_date")
                    );

                    leave.setReason(
                            r.getString("reason")
                    );

                    leave.setStatus(
                            r.getString("status")
                    );

                    list.add(leave);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    public int getApprovedLeaveDays(int employeeId, String leaveType) {

        String sql = """
            SELECT COALESCE(
                SUM(DATEDIFF(end_date, start_date) + 1),
                0
            )
            FROM leaves
            WHERE employee_id = ?
              AND leave_type = ?
              AND status = 'APPROVED'
            """;

        try (
                Connection c = DBConnection.getConnection();
                PreparedStatement s = c.prepareStatement(sql)
        ) {

            s.setInt(1, employeeId);
            s.setString(2, leaveType);

            try (ResultSet r = s.executeQuery()) {

                if (r.next()) {
                    return r.getInt(1);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }
    public boolean hasOverlappingLeave(
            int employeeId,
            String startDate,
            String endDate) {

        String sql = """
            SELECT COUNT(*)
            FROM leaves
            WHERE employee_id = ?
              AND status IN ('PENDING', 'APPROVED')
              AND start_date <= ?
              AND end_date >= ?
            """;

        try (
                Connection c = DBConnection.getConnection();
                PreparedStatement s = c.prepareStatement(sql)
        ) {

            s.setInt(1, employeeId);
            s.setString(2, endDate);
            s.setString(3, startDate);

            try (ResultSet r = s.executeQuery()) {

                if (r.next()) {
                    return r.getInt(1) > 0;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    public int getPendingLeaveDays(int employeeId, String leaveType) {

        String sql = """
            SELECT COALESCE(
                SUM(DATEDIFF(end_date, start_date) + 1),
                0
            )
            FROM leaves
            WHERE employee_id = ?
              AND leave_type = ?
              AND status = 'PENDING'
            """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, employeeId);
            statement.setString(2, leaveType);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    return resultSet.getInt(1);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }
}