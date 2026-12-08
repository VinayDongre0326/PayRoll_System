package dao;

import model.Attendance;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AttendenceDAO {


    // ==========================================
    // MARK PRESENT / ABSENT
    // ==========================================

    public boolean markAttendance(
            Attendance attendance) {

        String sql =
                "INSERT INTO attendance " +
                        "(employee_id, attendance_date, status) " +
                        "VALUES (?, ?, ?)";

        try (Connection connection =
                     DBConnection.getConnection();

             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(
                    1,
                    attendance.getEmployeeId()
            );

            statement.setString(
                    2,
                    attendance.getAttendanceDate()
            );

            statement.setString(
                    3,
                    attendance.getStatus()
            );

            int rows =
                    statement.executeUpdate();

            return rows > 0;

        } catch (java.sql.SQLIntegrityConstraintViolationException e) {

            System.out.println(
                    "Attendance already exists for this employee and date."
            );

            return false;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }


    // ==========================================
    // GET ALL ATTENDANCE
    // ==========================================


    public List<Attendance> getAllAttendance() {

        List<Attendance> list = new ArrayList<>();

        String sql = """
            SELECT 
                a.attendance_id,
                a.employee_id,
                CONCAT(e.first_name, ' ', e.last_name) AS employee_name,
                a.attendance_date,
                a.status
            FROM attendance a
            JOIN employees e
                ON a.employee_id = e.employee_id
            ORDER BY a.attendance_date DESC
            """;

        try (Connection c = DBConnection.getConnection();
             PreparedStatement s = c.prepareStatement(sql);
             ResultSet r = s.executeQuery()) {

            while (r.next()) {

                Attendance a = new Attendance();

                a.setAttendanceId(r.getInt("attendance_id"));
                a.setEmployeeId(r.getInt("employee_id"));
                a.setEmployeeName(r.getString("employee_name"));
                a.setAttendanceDate(r.getString("attendance_date"));
                a.setStatus(r.getString("status"));

                list.add(a);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ==========================================
    // PRESENT TODAY COUNT
    // ==========================================

    public int getPresentTodayCount() {

        String sql =
                "SELECT COUNT(*) FROM attendance " +
                        "WHERE attendance_date = CURDATE() " +
                        "AND status = 'PRESENT'";

        try (Connection connection =
                     DBConnection.getConnection();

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
    // Get total attendance/working days for an employee in a month
    public int getWorkingDaysForMonth(
            int employeeId,
            String month) {

        String sql = """
            SELECT COUNT(*)
            FROM attendance
            WHERE employee_id = ?
              AND attendance_date >= ?
              AND attendance_date < ?
            """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            java.time.LocalDate startDate =
                    java.time.LocalDate.parse(month + "-01");

            java.time.LocalDate endDate =
                    startDate.plusMonths(1);

            statement.setInt(1, employeeId);
            statement.setDate(
                    2,
                    java.sql.Date.valueOf(startDate)
            );
            statement.setDate(
                    3,
                    java.sql.Date.valueOf(endDate)
            );

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                if (resultSet.next()) {
                    return resultSet.getInt(1);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }


    // Get present days for an employee in a month
    public int getPresentDaysForMonth(
            int employeeId,
            String month) {

        String sql = """
            SELECT COUNT(*)
            FROM attendance
            WHERE employee_id = ?
              AND attendance_date >= ?
              AND attendance_date < ?
              AND status = 'PRESENT'
            """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            java.time.LocalDate startDate =
                    java.time.LocalDate.parse(month + "-01");

            java.time.LocalDate endDate =
                    startDate.plusMonths(1);

            statement.setInt(1, employeeId);
            statement.setDate(
                    2,
                    java.sql.Date.valueOf(startDate)
            );
            statement.setDate(
                    3,
                    java.sql.Date.valueOf(endDate)
            );

            try (ResultSet resultSet =
                         statement.executeQuery()) {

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