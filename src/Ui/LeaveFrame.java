package Ui;

import model.Leave;
import service.LeaveService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class LeaveFrame extends JFrame {

    private LeaveService leaveService;

    private JTable leaveTable;
    private DefaultTableModel tableModel;


    public LeaveFrame() {

        leaveService = new LeaveService();

        // ==========================================
        // FRAME
        // ==========================================

        setTitle("Leave Management");

        setSize(1050, 550);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );


        // ==========================================
        // MAIN PANEL
        // ==========================================

        JPanel mainPanel =
                new JPanel(new BorderLayout(10, 10));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        20, 20, 20, 20
                )
        );


        // ==========================================
        // TITLE
        // ==========================================

        JLabel titleLabel =
                new JLabel("Leave Management");

        titleLabel.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        24
                )
        );

        mainPanel.add(
                titleLabel,
                BorderLayout.NORTH
        );


        // ==========================================
        // TABLE
        // ==========================================

        String[] columns = {
                "Leave ID",
                "Employee",
                "Leave Type",
                "Start Date",
                "End Date",
                "Days",
                "Reason",
                "Status"
        };


        tableModel =
                new DefaultTableModel(
                        columns,
                        0
                ) {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column
                    ) {
                        return false;
                    }
                };


        leaveTable =
                new JTable(tableModel);

        leaveTable.setRowHeight(28);

        leaveTable.setAutoCreateRowSorter(true);


        JScrollPane scrollPane =
                new JScrollPane(leaveTable);


        mainPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );


        // ==========================================
        // APPROVE BUTTON
        // ==========================================

        JButton approveButton =
                new JButton("Approve");

        approveButton.addActionListener(e -> {

            updateSelectedLeave("APPROVED");
        });


        // ==========================================
        // REJECT BUTTON
        // ==========================================

        JButton rejectButton =
                new JButton("Reject");

        rejectButton.addActionListener(e -> {

            updateSelectedLeave("REJECTED");
        });


        // ==========================================
        // REFRESH BUTTON
        // ==========================================

        JButton refreshButton =
                new JButton("Refresh");

        refreshButton.addActionListener(e -> {

            loadLeaves();
        });


        // ==========================================
        // BUTTON PANEL
        // ==========================================

        JPanel buttonPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT
                        )
                );

        buttonPanel.add(approveButton);

        buttonPanel.add(rejectButton);

        buttonPanel.add(refreshButton);


        mainPanel.add(
                buttonPanel,
                BorderLayout.SOUTH
        );


        // ==========================================
        // ADD MAIN PANEL
        // ==========================================

        add(mainPanel);


        // ==========================================
        // LOAD DATA
        // ==========================================

        loadLeaves();
    }


    // ==========================================
    // LOAD LEAVES
    // ==========================================

    private void loadLeaves() {

        tableModel.setRowCount(0);


        List<Leave> leaves =
                leaveService.getAllLeaves();


        for (Leave leave : leaves) {

            Object[] row = {

                    leave.getLeaveId(),

                    leave.getEmployeeName(),

                    leave.getLeaveType(),

                    leave.getStartDate(),

                    leave.getEndDate(),

                    leave.getLeaveDays(),

                    leave.getReason(),

                    leave.getStatus()
            };


            tableModel.addRow(row);
        }
    }


    // ==========================================
    // APPROVE / REJECT
    // ==========================================

    private void updateSelectedLeave(
            String status) {

        int selectedRow =
                leaveTable.getSelectedRow();


        // ==========================================
        // NO ROW SELECTED
        // ==========================================

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a leave request.",
                    "Selection Required",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        // ==========================================
        // CONVERT SORTED ROW TO MODEL ROW
        // ==========================================

        int modelRow =
                leaveTable.convertRowIndexToModel(
                        selectedRow
                );


        int leaveId =
                (int) tableModel.getValueAt(
                        modelRow,
                        0
                );


        String currentStatus =
                tableModel.getValueAt(
                        modelRow,
                        7
                ).toString();


        // ==========================================
        // CHECK CURRENT STATUS
        // ==========================================

        if (!currentStatus.equalsIgnoreCase("PENDING")) {

            JOptionPane.showMessageDialog(
                    this,
                    "This leave has already been "
                            + currentStatus.toLowerCase()
                            + ".",
                    "Already Processed",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        // ==========================================
        // CONFIRM ACTION
        // ==========================================

        int result =
                JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to "
                                + status.toLowerCase()
                                + " this leave?",
                        "Confirm Action",
                        JOptionPane.YES_NO_OPTION
                );


        if (result != JOptionPane.YES_OPTION) {

            return;
        }


        // ==========================================
        // UPDATE STATUS
        // ==========================================

        boolean success =
                leaveService.updateLeaveStatus(
                        leaveId,
                        status
                );


        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Leave "
                            + status.toLowerCase()
                            + " successfully.",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            loadLeaves();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to update leave status.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}