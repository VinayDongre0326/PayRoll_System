package service;

import dao.LeaveTypeDAO;
import model.LeaveType;

import java.util.ArrayList;
import java.util.List;

public class LeaveTypeService {

    private LeaveTypeDAO leaveTypeDAO;


    // ==========================================
    // CONSTRUCTOR
    // ==========================================

    public LeaveTypeService() {

        leaveTypeDAO =
                new LeaveTypeDAO();
    }


    // ==========================================
    // GET ALL LEAVE TYPES
    // ==========================================

    public List<LeaveType> getAllLeaveTypes() {

        List<LeaveType> list =
                leaveTypeDAO.getAllLeaveTypes();

        if (list == null) {
            return new ArrayList<>();
        }

        return list;
    }


    // ==========================================
    // GET LEAVE TYPE BY NAME
    // ==========================================

    public LeaveType getLeaveTypeByName(
            String leaveTypeName) {

        if (leaveTypeName == null ||
                leaveTypeName.trim().isEmpty()) {

            return null;
        }

        return leaveTypeDAO.getLeaveTypeByName(
                leaveTypeName
        );
    }


    // ==========================================
    // GET ANNUAL DAYS
    // ==========================================

    public int getAnnualDays(
            String leaveTypeName) {

        LeaveType leaveType =
                getLeaveTypeByName(
                        leaveTypeName
                );

        if (leaveType == null) {
            return 0;
        }

        return leaveType.getAnnualDays();
    }
}