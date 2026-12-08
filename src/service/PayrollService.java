package service;

import dao.PayrollDAO;
import model.Payroll;
import model.Salary;
import java.util.ArrayList;
import java.util.List;

public class PayrollService {

    private PayrollDAO payrollDAO;
    private SalaryService salaryService;
    private AttendanceService attendanceService;
    public PayrollService() {
        payrollDAO = new PayrollDAO();
        salaryService = new SalaryService();
        attendanceService = new AttendanceService();
    }

    // =========================================================
    // 1. Get current payroll total
    // Used by Dashboard
    // =========================================================

    public double getCurrentPayroll() {

        return payrollDAO.getCurrentPayroll();
    }


    // =========================================================
    // 2. Add Payroll
    // =========================================================

    public boolean addPayroll(Payroll payroll) {

        if (payroll == null) {
            return false;
        }

        if (payroll.getEmployeeId() <= 0) {
            return false;
        }

        if (payroll.getPayrollMonth() == null ||
                payroll.getPayrollMonth().trim().isEmpty()) {
            return false;
        }

        if (payroll.getWorkingDays() <= 0) {
            return false;
        }

        if (payroll.getPresentDays() < 0 ||
                payroll.getPresentDays() > payroll.getWorkingDays()) {
            return false;
        }

        if (payroll.getGrossSalary() < 0 ||
                payroll.getTotalDeduction() < 0 ||
                payroll.getNetSalary() < 0) {
            return false;
        }

        // Prevent duplicate payroll
        if (payrollDAO.payrollExists(
                payroll.getEmployeeId(),
                payroll.getPayrollMonth())) {

            return false;
        }

        return payrollDAO.addPayroll(payroll);
    }


    // =========================================================
    // 3. Get all payroll records
    // =========================================================

    public List<Payroll> getAllPayrolls() {

        List<Payroll> list =
                payrollDAO.getAllPayrolls();

        if (list == null) {
            return new ArrayList<>();
        }

        return list;
    }
    public List<Payroll> searchPayrolls(
            int employeeId,
            String month,
            String status) {

        // Validate employee ID
        if (employeeId < 0) {
            return new ArrayList<>();
        }

        // Validate month
        if (month != null
                && !month.trim().isEmpty()
                && !month.matches("\\d{4}-\\d{2}")) {

            return new ArrayList<>();
        }

        // Validate status
        if (status != null
                && !status.trim().isEmpty()
                && !status.equalsIgnoreCase("All Status")
                && !status.equalsIgnoreCase("PENDING")
                && !status.equalsIgnoreCase("PAID")) {

            return new ArrayList<>();
        }

        return payrollDAO.searchPayrolls(
                employeeId,
                month,
                status
        );
    }

    // =========================================================
    // 4. Get payroll by ID
    // =========================================================

    public Payroll getPayrollById(int payrollId) {

        if (payrollId <= 0) {
            return null;
        }

        return payrollDAO.getPayrollById(payrollId);
    }


    // =========================================================
    // 5. Get employee payroll history
    // =========================================================

    public List<Payroll> getPayrollsByEmployeeId(
            int employeeId) {

        if (employeeId <= 0) {
            return new ArrayList<>();
        }

        List<Payroll> list =
                payrollDAO.getPayrollsByEmployeeId(employeeId);

        if (list == null) {
            return new ArrayList<>();
        }

        return list;
    }


    // =========================================================
    // 6. Update Payroll
    // =========================================================

    public boolean updatePayroll(Payroll payroll) {

        if (payroll == null) {
            return false;
        }

        if (payroll.getPayrollId() <= 0) {
            return false;
        }

        if (payroll.getEmployeeId() <= 0) {
            return false;
        }

        if (payroll.getPayrollMonth() == null ||
                payroll.getPayrollMonth().trim().isEmpty()) {
            return false;
        }

        if (payroll.getWorkingDays() <= 0) {
            return false;
        }

        if (payroll.getPresentDays() < 0 ||
                payroll.getPresentDays() > payroll.getWorkingDays()) {
            return false;
        }

        if (payroll.getGrossSalary() < 0 ||
                payroll.getTotalDeduction() < 0 ||
                payroll.getNetSalary() < 0) {
            return false;
        }

        return payrollDAO.updatePayroll(payroll);
    }


    // =========================================================
    // 7. Delete Payroll
    // =========================================================

    public boolean deletePayroll(int payrollId) {

        if (payrollId <= 0) {
            return false;
        }

        return payrollDAO.deletePayroll(payrollId);
    }


    // =========================================================
    // 8. Update Payment Status
    // =========================================================

    public boolean updatePaymentStatus(
            int payrollId,
            String paymentStatus) {

        if (payrollId <= 0) {
            return false;
        }

        if (paymentStatus == null ||
                paymentStatus.trim().isEmpty()) {
            return false;
        }

        String status =
                paymentStatus.trim().toUpperCase();

        if (!status.equals("PENDING") &&
                !status.equals("PAID")) {
            return false;
        }

        return payrollDAO.updatePaymentStatus(
                payrollId,
                status
        );
    }


    // =========================================================
    // 9. Check duplicate payroll
    // =========================================================

    public boolean payrollExists(
            int employeeId,
            String payrollMonth) {

        if (employeeId <= 0) {
            return false;
        }

        if (payrollMonth == null ||
                payrollMonth.trim().isEmpty()) {
            return false;
        }

        return payrollDAO.payrollExists(
                employeeId,
                payrollMonth
        );
    }
    // =========================================================
// Automatic Payroll Generation
// =========================================================

    public Payroll generatePayroll(
            int employeeId,
            String payrollMonth) {

        // Basic validation
        if (employeeId <= 0) {
            return null;
        }

        if (payrollMonth == null ||
                payrollMonth.trim().isEmpty()) {
            return null;
        }

        // -----------------------------------------------------
        // 1. Check duplicate payroll
        // -----------------------------------------------------

        if (payrollDAO.payrollExists(
                employeeId,
                payrollMonth)) {

            return null;
        }

        // -----------------------------------------------------
        // 2. Get employee salary history
        // -----------------------------------------------------

        List<Salary> salaryList =
                salaryService.getSalariesByEmployeeId(
                        employeeId
                );

        if (salaryList == null ||
                salaryList.isEmpty()) {

            return null;
        }

        // SalaryDAO returns latest salary first
        Salary salary = salaryList.get(0);

        // -----------------------------------------------------
        // 3. Get attendance information
        // -----------------------------------------------------

        int workingDays =
                attendanceService.getWorkingDaysForMonth(
                        employeeId,
                        payrollMonth
                );

        int presentDays =
                attendanceService.getPresentDaysForMonth(
                        employeeId,
                        payrollMonth
                );

        // No attendance → cannot generate payroll
        if (workingDays <= 0) {
            return null;
        }

        // -----------------------------------------------------
        // 4. Calculate salary
        // -----------------------------------------------------

        double grossSalary =
                salary.getGrossSalary();

        double totalDeduction =
                salary.getTotalDeduction();

        double netSalary =
                salary.getNetSalary();

        // -----------------------------------------------------
        // 5. Create Payroll object
        // -----------------------------------------------------

        Payroll payroll = new Payroll(
                employeeId,
                payrollMonth + "-01",
                workingDays,
                presentDays,
                grossSalary,
                totalDeduction,
                netSalary
        );

        // -----------------------------------------------------
        // 6. Save payroll
        // -----------------------------------------------------

        boolean saved =
                payrollDAO.addPayroll(payroll);

        if (saved) {
            return payroll;
        }

        return null;
    }
}