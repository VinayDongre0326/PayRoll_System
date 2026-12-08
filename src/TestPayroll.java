import model.Payroll;
import service.PayrollService;

public class TestPayroll {

    public static void main(String[] args) {

        PayrollService payrollService = new PayrollService();

        int employeeId = 1;
        String month = "2026-09";

        Payroll payroll = payrollService.generatePayroll(employeeId, month);

        if (payroll != null) {

            System.out.println("Payroll generated successfully!");
            System.out.println("----------------------------");

            System.out.println("Employee ID: " + payroll.getEmployeeId());
            System.out.println("Month: " + payroll.getPayrollMonth());

            System.out.println("Working Days: " + payroll.getWorkingDays());
            System.out.println("Present Days: " + payroll.getPresentDays());

            System.out.println("Gross Salary: ₹" + payroll.getGrossSalary());
            System.out.println("Total Deduction: ₹" + payroll.getTotalDeduction());
            System.out.println("Net Salary: ₹" + payroll.getNetSalary());

        } else {

            System.out.println("Payroll generation failed.");
        }
    }
}