package dao;

import model.LeaveType;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class LeaveTypeDAO {

    // ==========================================
    // GET ALL LEAVE TYPES
    // ==========================================

    public List<LeaveType> getAllLeaveTypes() {

        List<LeaveType> list =
                new ArrayList<>();

        String sql = """
                SELECT
                    leave_type_id,
                    leave_type_name,
                    annual_days
                FROM leave_types
                ORDER BY leave_type_id
                """;

        try (
                Connection c = DBConnection.getConnection();
                PreparedStatement s =
                        c.prepareStatement(sql);
                ResultSet r =
                        s.executeQuery()
        ) {

            while (r.next()) {

                LeaveType leaveType =
                        new LeaveType();

                leaveType.setLeaveTypeId(
                        r.getInt("leave_type_id")
                );

                leaveType.setLeaveTypeName(
                        r.getString("leave_type_name")
                );

                leaveType.setAnnualDays(
                        r.getInt("annual_days")
                );

                list.add(leaveType);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }


    // ==========================================
    // GET LEAVE TYPE BY NAME
    // ==========================================

    public LeaveType getLeaveTypeByName(
            String leaveTypeName) {

        String sql = """
                SELECT
                    leave_type_id,
                    leave_type_name,
                    annual_days
                FROM leave_types
                WHERE leave_type_name = ?
                """;

        try (
                Connection c = DBConnection.getConnection();
                PreparedStatement s =
                        c.prepareStatement(sql)
        ) {

            s.setString(1, leaveTypeName);

            try (ResultSet r = s.executeQuery()) {

                if (r.next()) {

                    LeaveType leaveType =
                            new LeaveType();

                    leaveType.setLeaveTypeId(
                            r.getInt("leave_type_id")
                    );

                    leaveType.setLeaveTypeName(
                            r.getString("leave_type_name")
                    );

                    leaveType.setAnnualDays(
                            r.getInt("annual_days")
                    );

                    return leaveType;
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }
}