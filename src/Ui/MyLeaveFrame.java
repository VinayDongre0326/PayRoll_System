package Ui;

import model.Leave;
import service.LeaveService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MyLeaveFrame extends JFrame {

    private int employeeId;

    private LeaveService leaveService;

    private JTable leaveTable;

    private DefaultTableModel tableModel;


    public MyLeaveFrame(int employeeId) {

        this.employeeId = employeeId;

        leaveService = new LeaveService();


        // ==========================================
        // FRAME
        // ==========================================

        setTitle("My Leave");

        setSize(950, 600);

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
                        20,
                        20,
                        20,
                        20
                )
        );


        // ==========================================
        // TITLE
        // ==========================================

        JLabel titleLabel =
                new JLabel("My Leave");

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
        // TOP PANEL - LEAVE BALANCE
        // ==========================================

        JPanel balancePanel =
                new JPanel(
                        new GridLayout(
                                1,
                                3,
                                15,
                                0
                        )
                );

        balancePanel.setBorder(
                BorderFactory.createTitledBorder(
                        "Leave Balance"
                )
        );


        // ==========================================
        // CASUAL LEAVE
        // ==========================================

        int casualUsed =
                leaveService.getApprovedLeaveDays(
                        employeeId,
                        "Casual Leave"
                );

        int casualBalance =
                10 - casualUsed;

        if (casualBalance < 0) {
            casualBalance = 0;
        }


        JLabel casualLabel =
                new JLabel(
                        "Casual Leave: "
                                + casualBalance
                                + " days",
                        SwingConstants.CENTER
                );

        casualLabel.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        16
                )
        );


        // ==========================================
        // SICK LEAVE
        // ==========================================

        int sickUsed =
                leaveService.getApprovedLeaveDays(
                        employeeId,
                        "Sick Leave"
                );

        int sickBalance =
                8 - sickUsed;

        if (sickBalance < 0) {
            sickBalance = 0;
        }


        JLabel sickLabel =
                new JLabel(
                        "Sick Leave: "
                                + sickBalance
                                + " days",
                        SwingConstants.CENTER
                );

        sickLabel.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        16
                )
        );


        // ==========================================
        // EARNED LEAVE
        // ==========================================

        int earnedUsed =
                leaveService.getApprovedLeaveDays(
                        employeeId,
                        "Earned Leave"
                );

        int earnedBalance =
                12 - earnedUsed;

        if (earnedBalance < 0) {
            earnedBalance = 0;
        }


        JLabel earnedLabel =
                new JLabel(
                        "Earned Leave: "
                                + earnedBalance
                                + " days",
                        SwingConstants.CENTER
                );

        earnedLabel.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        16
                )
        );


        balancePanel.add(casualLabel);
        balancePanel.add(sickLabel);
        balancePanel.add(earnedLabel);


        // ==========================================
        // CENTER PANEL
        // ==========================================

        JPanel centerPanel =
                new JPanel(new BorderLayout(10, 10));

        centerPanel.add(
                balancePanel,
                BorderLayout.NORTH
        );


        // ==========================================
        // TABLE
        // ==========================================

        String[] columns = {
                "Leave ID",
                "Leave Type",
                "Start Date",
                "End Date",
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


        centerPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );


        mainPanel.add(
                centerPanel,
                BorderLayout.CENTER
        );


        // ==========================================
        // APPLY + REFRESH
        // ==========================================

        JButton applyButton =
                new JButton("Apply Leave");


        applyButton.addActionListener(e -> {

            ApplyLeaveFrame applyLeaveFrame =
                    new ApplyLeaveFrame(employeeId);

            applyLeaveFrame.setVisible(true);
        });


        JButton refreshButton =
                new JButton("Refresh");


        refreshButton.addActionListener(e -> {

            loadLeaves();

            refreshBalance();
        });


        JPanel buttonPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT
                        )
                );


        buttonPanel.add(applyButton);

        buttonPanel.add(refreshButton);


        mainPanel.add(
                buttonPanel,
                BorderLayout.SOUTH
        );


        add(mainPanel);


        // ==========================================
        // INITIAL LOAD
        // ==========================================

        loadLeaves();
    }


    // ==========================================
    // LOAD LEAVE HISTORY
    // ==========================================

    private void loadLeaves() {

        tableModel.setRowCount(0);


        List<Leave> leaves =
                leaveService.getLeavesByEmployeeId(
                        employeeId
                );


        for (Leave leave : leaves) {

            Object[] row = {

                    leave.getLeaveId(),

                    leave.getLeaveType(),

                    leave.getStartDate(),

                    leave.getEndDate(),

                    leave.getReason(),

                    leave.getStatus()
            };


            tableModel.addRow(row);
        }
    }


    // ==========================================
    // REFRESH BALANCE
    // ==========================================

    private void refreshBalance() {

        // The frame is recreated when Refresh is needed
        // for the balance values.

        dispose();

        new MyLeaveFrame(employeeId)
                .setVisible(true);
    }
}