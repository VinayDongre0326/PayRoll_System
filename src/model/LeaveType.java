package model;

public class LeaveType {

    private int leaveTypeId;
    private String leaveTypeName;
    private int annualDays;


    // ==========================================
    // DEFAULT CONSTRUCTOR
    // ==========================================

    public LeaveType() {
    }


    // ==========================================
    // CONSTRUCTOR
    // ==========================================

    public LeaveType(
            int leaveTypeId,
            String leaveTypeName,
            int annualDays) {

        this.leaveTypeId = leaveTypeId;
        this.leaveTypeName = leaveTypeName;
        this.annualDays = annualDays;
    }


    // ==========================================
    // LEAVE TYPE ID
    // ==========================================

    public int getLeaveTypeId() {
        return leaveTypeId;
    }

    public void setLeaveTypeId(int leaveTypeId) {
        this.leaveTypeId = leaveTypeId;
    }


    // ==========================================
    // LEAVE TYPE NAME
    // ==========================================

    public String getLeaveTypeName() {
        return leaveTypeName;
    }

    public void setLeaveTypeName(String leaveTypeName) {
        this.leaveTypeName = leaveTypeName;
    }


    // ==========================================
    // ANNUAL DAYS
    // ==========================================

    public int getAnnualDays() {
        return annualDays;
    }

    public void setAnnualDays(int annualDays) {
        this.annualDays = annualDays;
    }


    // ==========================================
    // TO STRING
    // ==========================================

    @Override
    public String toString() {
        return leaveTypeName;
    }
}