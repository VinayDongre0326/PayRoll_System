package service;

import dao.SalaryDAO;
import model.Salary;

import java.util.ArrayList;
import java.util.List;

public class SalaryService {

    private SalaryDAO salaryDAO;

    public SalaryService() {
        salaryDAO = new SalaryDAO();
    }


    // ==========================================
    // ADD SALARY
    // ==========================================

    public boolean addSalary(Salary salary) {

        if (salary == null) {
            return false;
        }

        if (salary.getEmployeeId() <= 0) {
            return false;
        }

        if (salary.getBasicSalary() <= 0) {
            return false;
        }

        if (salary.getHra() < 0 ||
                salary.getAllowances() < 0 ||
                salary.getBonus() < 0 ||
                salary.getPf() < 0 ||
                salary.getTax() < 0 ||
                salary.getOtherDeductions() < 0) {

            return false;
        }

        if (salary.getEffectiveFrom() == null ||
                salary.getEffectiveFrom().trim().isEmpty()) {

            return false;
        }

        return salaryDAO.addSalary(salary);
    }


    // ==========================================
    // GET ALL SALARIES
    // ==========================================

    public List<Salary> getAllSalaries() {

        List<Salary> list =
                salaryDAO.getAllSalaries();

        if (list == null) {
            return new ArrayList<>();
        }

        return list;
    }


    // ==========================================
    // GET SALARY BY ID
    // ==========================================

    public Salary getSalaryById(int salaryId) {

        if (salaryId <= 0) {
            return null;
        }

        return salaryDAO.getSalaryById(salaryId);
    }


    // ==========================================
    // GET SALARY BY EMPLOYEE
    // ==========================================

    public List<Salary> getSalariesByEmployeeId(
            int employeeId) {

        if (employeeId <= 0) {
            return new ArrayList<>();
        }

        List<Salary> list =
                salaryDAO.getSalariesByEmployeeId(
                        employeeId
                );

        if (list == null) {
            return new ArrayList<>();
        }

        return list;
    }


    // ==========================================
    // UPDATE SALARY
    // ==========================================

    public boolean updateSalary(Salary salary) {

        if (salary == null) {
            return false;
        }

        if (salary.getSalaryId() <= 0) {
            return false;
        }

        if (salary.getEmployeeId() <= 0) {
            return false;
        }

        if (salary.getBasicSalary() <= 0) {
            return false;
        }

        if (salary.getHra() < 0 ||
                salary.getAllowances() < 0 ||
                salary.getBonus() < 0 ||
                salary.getPf() < 0 ||
                salary.getTax() < 0 ||
                salary.getOtherDeductions() < 0) {

            return false;
        }

        if (salary.getEffectiveFrom() == null ||
                salary.getEffectiveFrom().trim().isEmpty()) {

            return false;
        }

        return salaryDAO.updateSalary(salary);
    }


    // ==========================================
    // DELETE SALARY
    // ==========================================

    public boolean deleteSalary(int salaryId) {

        if (salaryId <= 0) {
            return false;
        }

        return salaryDAO.deleteSalary(salaryId);
    }


    // ==========================================
    // CALCULATE GROSS SALARY
    // ==========================================

    public double calculateGrossSalary(
            Salary salary) {

        if (salary == null) {
            return 0;
        }

        return salary.getGrossSalary();
    }


    // ==========================================
    // CALCULATE TOTAL DEDUCTION
    // ==========================================

    public double calculateTotalDeduction(
            Salary salary) {

        if (salary == null) {
            return 0;
        }

        return salary.getTotalDeduction();
    }


    // ==========================================
    // CALCULATE NET SALARY
    // ==========================================

    public double calculateNetSalary(
            Salary salary) {

        if (salary == null) {
            return 0;
        }

        return salary.getNetSalary();
    }
}