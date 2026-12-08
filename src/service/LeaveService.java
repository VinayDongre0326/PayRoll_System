package service;

import dao.LeaveDAO;
import model.Leave;
import model.LeaveType;

import java.util.ArrayList;
import java.util.List;

public class LeaveService {

    private LeaveDAO leaveDAO;
    private LeaveTypeService leaveTypeService;

    public LeaveService() {
        leaveDAO = new LeaveDAO();
        leaveTypeService = new LeaveTypeService();
    }

    // Add leave application
    public boolean addLeave(Leave leave) {

        if (leave == null) {
            return false;
        }

        if (leave.getEmployeeId() <= 0) {
            return false;
        }

        if (leave.getLeaveType() == null ||
                leave.getLeaveType().trim().isEmpty()) {
            return false;
        }

        if (leave.getStartDate() == null ||
                leave.getEndDate() == null) {
            return false;
        }

        if (leave.getStartDate().compareTo(leave.getEndDate()) > 0) {
            return false;
        }

        if (leave.getReason() == null ||
                leave.getReason().trim().isEmpty()) {
            return false;
        }

        // Check overlapping leave
        if (hasOverlappingLeave(
                leave.getEmployeeId(),
                leave.getStartDate(),
                leave.getEndDate())) {

            return false;
        }

        return leaveDAO.addLeave(leave);
    }


    // Get all leaves
    public List<Leave> getAllLeaves() {

        List<Leave> list = leaveDAO.getAllLeaves();

        if (list == null) {
            return new ArrayList<>();
        }

        return list;
    }


    // Get leaves of particular employee
    public List<Leave> getLeavesByEmployeeId(int employeeId) {

        if (employeeId <= 0) {
            return new ArrayList<>();
        }

        List<Leave> list =
                leaveDAO.getLeavesByEmployeeId(employeeId);

        if (list == null) {
            return new ArrayList<>();
        }

        return list;
    }


    // Approve / Reject leave
    public boolean updateLeaveStatus(int leaveId, String status) {

        if (leaveId <= 0 || status == null) {
            return false;
        }

        status = status.toUpperCase();

        if (!status.equals("APPROVED") &&
                !status.equals("REJECTED")) {

            return false;
        }

        return leaveDAO.updateLeaveStatus(leaveId, status);
    }


    // Pending leave count
    public int getPendingLeaveCount() {
        return leaveDAO.getPendingLeaveCount();
    }


    // Get approved leave days
    public int getApprovedLeaveDays(
            int employeeId,
            String leaveType) {

        if (employeeId <= 0 ||
                leaveType == null ||
                leaveType.trim().isEmpty()) {

            return 0;
        }

        return leaveDAO.getApprovedLeaveDays(
                employeeId,
                leaveType);
    }


    // Get leave balance from database configuration
    public int getLeaveBalance(
            int employeeId,
            String leaveTypeName) {

        if (employeeId <= 0 ||
                leaveTypeName == null ||
                leaveTypeName.trim().isEmpty()) {

            return 0;
        }

        // Get allocation from leave_types table
        LeaveType leaveType =
                leaveTypeService.getLeaveTypeByName(leaveTypeName);

        if (leaveType == null) {
            return 0;
        }

        int allocatedDays =
                leaveType.getAnnualDays();

        // Get already approved days
        int approvedDays =
                getApprovedLeaveDays(
                        employeeId,
                        leaveTypeName);

        int balance =
                allocatedDays - approvedDays;

        return Math.max(balance, 0);
    }


    // Check overlapping leave
    public boolean hasOverlappingLeave(
            int employeeId,
            String startDate,
            String endDate) {

        if (employeeId <= 0 ||
                startDate == null ||
                endDate == null) {

            return false;
        }

        return leaveDAO.hasOverlappingLeave(
                employeeId,
                startDate,
                endDate);
    }
    public int getPendingLeaveDays(
            int employeeId,
            String leaveType) {

        if (employeeId <= 0 ||
                leaveType == null ||
                leaveType.trim().isEmpty()) {

            return 0;
        }

        return leaveDAO.getPendingLeaveDays(
                employeeId,
                leaveType);
    }
    public boolean hasEnoughLeaveBalance(
            int employeeId,
            String leaveType,
            long requestedDays) {

        if (employeeId <= 0 ||
                leaveType == null ||
                leaveType.trim().isEmpty() ||
                requestedDays <= 0) {

            return false;
        }

        int allocatedDays =
                leaveTypeService.getAnnualDays(leaveType);

        int approvedDays =
                getApprovedLeaveDays(
                        employeeId,
                        leaveType);

        int pendingDays =
                getPendingLeaveDays(
                        employeeId,
                        leaveType);

        long usedOrReservedDays =
                (long) approvedDays + pendingDays;

        long remainingDays =
                allocatedDays - usedOrReservedDays;

        return requestedDays <= remainingDays;
    }
}