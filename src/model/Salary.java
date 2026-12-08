package model;

public class Salary {

    private int salaryId;
    private int employeeId;
    private String employeeName;

    private double basicSalary;
    private double hra;
    private double allowances;
    private double bonus;

    private double pf;
    private double tax;
    private double otherDeductions;

    private String effectiveFrom;


    // Default constructor
    public Salary() {
    }


    // Constructor for adding salary
    public Salary(
            int employeeId,
            double basicSalary,
            double hra,
            double allowances,
            double bonus,
            double pf,
            double tax,
            double otherDeductions,
            String effectiveFrom) {

        this.employeeId = employeeId;
        this.basicSalary = basicSalary;
        this.hra = hra;
        this.allowances = allowances;
        this.bonus = bonus;
        this.pf = pf;
        this.tax = tax;
        this.otherDeductions = otherDeductions;
        this.effectiveFrom = effectiveFrom;
    }


    // Getters and Setters

    public int getSalaryId() {
        return salaryId;
    }

    public void setSalaryId(int salaryId) {
        this.salaryId = salaryId;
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


    public double getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
    }


    public double getHra() {
        return hra;
    }

    public void setHra(double hra) {
        this.hra = hra;
    }


    public double getAllowances() {
        return allowances;
    }

    public void setAllowances(double allowances) {
        this.allowances = allowances;
    }


    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }


    public double getPf() {
        return pf;
    }

    public void setPf(double pf) {
        this.pf = pf;
    }


    public double getTax() {
        return tax;
    }

    public void setTax(double tax) {
        this.tax = tax;
    }


    public double getOtherDeductions() {
        return otherDeductions;
    }

    public void setOtherDeductions(double otherDeductions) {
        this.otherDeductions = otherDeductions;
    }


    public String getEffectiveFrom() {
        return effectiveFrom;
    }

    public void setEffectiveFrom(String effectiveFrom) {
        this.effectiveFrom = effectiveFrom;
    }


    // Gross Salary
    public double getGrossSalary() {

        return basicSalary
                + hra
                + allowances
                + bonus;
    }


    // Total Deduction
    public double getTotalDeduction() {

        return pf
                + tax
                + otherDeductions;
    }


    // Net Salary
    public double getNetSalary() {

        return getGrossSalary()
                - getTotalDeduction();
    }


    @Override
    public String toString() {

        return employeeName != null
                ? employeeName
                : String.valueOf(employeeId);
    }
}