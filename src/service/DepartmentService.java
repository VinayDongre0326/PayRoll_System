package service;

import dao.DepartmentDAO;
import model.Department;

import java.util.List;

public class DepartmentService {

    private DepartmentDAO departmentDAO;

    public DepartmentService() {
        departmentDAO =
                new DepartmentDAO();
    }


    // ==========================================
    // ADD
    // ==========================================

    public boolean addDepartment(
            Department department) {

        if (department == null) {

            System.out.println(
                    "Department cannot be null."
            );

            return false;
        }

        if (department.getDepartmentName() == null
                || department.getDepartmentName()
                .trim().isEmpty()) {

            System.out.println(
                    "Department name is required."
            );

            return false;
        }

        return departmentDAO.addDepartment(
                department
        );
    }


    // ==========================================
    // GET ALL
    // ==========================================

    public List<Department> getAllDepartments() {

        return departmentDAO.getAllDepartments();
    }


    // ==========================================
    // GET BY ID
    // ==========================================

    public Department getDepartmentById(
            int departmentId) {

        return departmentDAO.getDepartmentById(
                departmentId
        );
    }


    // ==========================================
    // UPDATE
    // ==========================================

    public boolean updateDepartment(
            Department department) {

        if (department == null) {

            System.out.println(
                    "Department cannot be null."
            );

            return false;
        }

        if (department.getDepartmentId() <= 0) {

            System.out.println(
                    "Invalid department ID."
            );

            return false;
        }

        if (department.getDepartmentName() == null
                || department.getDepartmentName()
                .trim().isEmpty()) {

            System.out.println(
                    "Department name is required."
            );

            return false;
        }

        return departmentDAO.updateDepartment(
                department
        );
    }


    // ==========================================
    // DELETE
    // ==========================================

    public boolean deleteDepartment(
            int departmentId) {

        if (departmentId <= 0) {

            System.out.println(
                    "Invalid department ID."
            );

            return false;
        }

        return departmentDAO.deleteDepartment(
                departmentId
        );
    }
}