package model;

public class Payroll {

    private int payrollId;
    private int employeeId;
    private String employeeName;

    private String payrollMonth;

    private int workingDays;
    private int presentDays;

    private double grossSalary;
    private double totalDeduction;
    private double netSalary;

    private String paymentStatus;
    private String processedDate;

    // Default constructor
    public Payroll() {
    }

    // Constructor for creating new payroll
    public Payroll(
            int employeeId,
            String payrollMonth,
            int workingDays,
            int presentDays,
            double grossSalary,
            double totalDeduction,
            double netSalary) {

        this.employeeId = employeeId;
        this.payrollMonth = payrollMonth;
        this.workingDays = workingDays;
        this.presentDays = presentDays;
        this.grossSalary = grossSalary;
        this.totalDeduction = totalDeduction;
        this.netSalary = netSalary;

        this.paymentStatus = "PENDING";
    }

    // Getters and Setters

    public int getPayrollId() {
        return payrollId;
    }

    public void setPayrollId(int payrollId) {
        this.payrollId = payrollId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getPayrollMonth() {
        return payrollMonth;
    }

    public void setPayrollMonth(String payrollMonth) {
        this.payrollMonth = payrollMonth;
    }

    public int getWorkingDays() {
        return workingDays;
    }

    public void setWorkingDays(int workingDays) {
        this.workingDays = workingDays;
    }

    public int getPresentDays() {
        return presentDays;
    }

    public void setPresentDays(int presentDays) {
        this.presentDays = presentDays;
    }

    public double getGrossSalary() {
        return grossSalary;
    }

    public void setGrossSalary(double grossSalary) {
        this.grossSalary = grossSalary;
    }

    public double getTotalDeduction() {
        return totalDeduction;
    }

    public void setTotalDeduction(double totalDeduction) {
        this.totalDeduction = totalDeduction;
    }

    public double getNetSalary() {
        return netSalary;
    }

    public void setNetSalary(double netSalary) {
        this.netSalary = netSalary;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getProcessedDate() {
        return processedDate;
    }

    public void setProcessedDate(String processedDate) {
        this.processedDate = processedDate;
    }

    @Override
    public String toString() {
        return employeeName != null
                ? employeeName
                : String.valueOf(employeeId);
    }
}