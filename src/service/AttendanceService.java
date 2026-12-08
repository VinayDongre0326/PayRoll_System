package service;

import dao.AttendenceDAO;
import model.Attendance;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class AttendanceService {

    private AttendenceDAO attendanceDAO;

    public AttendanceService() {

        attendanceDAO =
                new AttendenceDAO();
    }


    // ==========================================
    // MARK ATTENDANCE
    // ==========================================

    public boolean markAttendance(Attendance attendance) {

        if (attendance == null) {
            return false;
        }

        if (attendance.getEmployeeId() <= 0) {
            return false;
        }

        if (attendance.getAttendanceDate() == null ||
                attendance.getAttendanceDate().trim().isEmpty()) {
            return false;
        }

        // Validate date format
        try {
            LocalDate.parse(attendance.getAttendanceDate());
        } catch (DateTimeParseException e) {
            return false;
        }

        if (attendance.getStatus() == null ||
                attendance.getStatus().trim().isEmpty()) {
            return false;
        }

        if (!attendance.getStatus().equalsIgnoreCase("PRESENT") &&
                !attendance.getStatus().equalsIgnoreCase("ABSENT")) {
            return false;
        }

        return attendanceDAO.markAttendance(attendance);
    }

    // ==========================================
    // GET ALL ATTENDANCE
    // ==========================================

    public List<Attendance> getAllAttendance() {

        return attendanceDAO.getAllAttendance();
    }


    // ==========================================
    // PRESENT TODAY
    // ==========================================

    public int getPresentTodayCount() {

        return attendanceDAO
                .getPresentTodayCount();
    }
    // Get total attendance/working days for an employee in a month
    public int getWorkingDaysForMonth(
            int employeeId,
            String month) {

        if (employeeId <= 0 ||
                month == null ||
                month.trim().isEmpty()) {

            return 0;
        }

        return attendanceDAO.getWorkingDaysForMonth(
                employeeId,
                month
        );
    }


    // Get present days for an employee in a month
    public int getPresentDaysForMonth(
            int employeeId,
            String month) {

        if (employeeId <= 0 ||
                month == null ||
                month.trim().isEmpty()) {

            return 0;
        }

        return attendanceDAO.getPresentDaysForMonth(
                employeeId,
                month
        );
    }
}