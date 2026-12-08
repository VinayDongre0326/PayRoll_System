package Ui;

import model.Leave;
import model.LeaveType;
import service.LeaveService;
import service.LeaveTypeService;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class ApplyLeaveFrame extends JFrame {

    private LeaveService leaveService;
    private LeaveTypeService leaveTypeService;

    private int employeeId;

    private JComboBox<LeaveType> leaveTypeComboBox;
    private JTextField startDateField;
    private JTextField endDateField;
    private JTextArea reasonArea;

    public ApplyLeaveFrame(int employeeId) {

        this.employeeId = employeeId;

        setTitle("Apply Leave");
        setSize(500, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        leaveService = new LeaveService();
        leaveTypeService = new LeaveTypeService();

        // ==========================================
        // MAIN PANEL
        // ==========================================

        JPanel mainPanel =
                new JPanel(new BorderLayout());

        // ==========================================
        // TITLE
        // ==========================================

        JLabel titleLabel =
                new JLabel("Apply Leave");

        titleLabel.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        26
                )
        );

        titleLabel.setBorder(
                BorderFactory.createEmptyBorder(
                        20, 25, 20, 25
                )
        );

        mainPanel.add(
                titleLabel,
                BorderLayout.NORTH
        );

        // ==========================================
        // FORM
        // ==========================================

        JPanel formPanel =
                new JPanel(
                        new GridBagLayout()
                );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(8, 10, 8, 10);

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        // ==========================================
        // LEAVE TYPE
        // ==========================================

        gbc.gridx = 0;
        gbc.gridy = 0;

        formPanel.add(
                new JLabel("Leave Type:"),
                gbc
        );

        leaveTypeComboBox =
                new JComboBox<>();

        loadLeaveTypes();

        gbc.gridx = 1;

        formPanel.add(
                leaveTypeComboBox,
                gbc
        );

        // ==========================================
        // START DATE
        // ==========================================

        gbc.gridx = 0;
        gbc.gridy = 1;

        formPanel.add(
                new JLabel("Start Date:"),
                gbc
        );

        startDateField =
                new JTextField();

        gbc.gridx = 1;

        formPanel.add(
                startDateField,
                gbc
        );

        // ==========================================
        // END DATE
        // ==========================================

        gbc.gridx = 0;
        gbc.gridy = 2;

        formPanel.add(
                new JLabel("End Date:"),
                gbc
        );

        endDateField =
                new JTextField();

        gbc.gridx = 1;

        formPanel.add(
                endDateField,
                gbc
        );

        // ==========================================
        // REASON
        // ==========================================

        gbc.gridx = 0;
        gbc.gridy = 3;

        formPanel.add(
                new JLabel("Reason:"),
                gbc
        );

        reasonArea =
                new JTextArea(5, 20);

        reasonArea.setLineWrap(true);
        reasonArea.setWrapStyleWord(true);

        JScrollPane reasonScrollPane =
                new JScrollPane(reasonArea);

        gbc.gridx = 1;

        formPanel.add(
                reasonScrollPane,
                gbc
        );

        mainPanel.add(
                formPanel,
                BorderLayout.CENTER
        );

        // ==========================================
        // BUTTON
        // ==========================================

        JButton submitButton =
                new JButton("Submit Leave");

        JPanel buttonPanel =
                new JPanel();

        buttonPanel.add(submitButton);

        mainPanel.add(
                buttonPanel,
                BorderLayout.SOUTH
        );

        // ==========================================
        // SUBMIT
        // ==========================================

        submitButton.addActionListener(
                e -> submitLeave()
        );

        add(mainPanel);
    }


    // ==========================================
    // LOAD LEAVE TYPES FROM DATABASE
    // ==========================================

    private void loadLeaveTypes() {

        List<LeaveType> leaveTypes =
                leaveTypeService.getAllLeaveTypes();

        if (leaveTypes.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "No leave types found in database.",
                    "Leave Type Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        for (LeaveType leaveType : leaveTypes) {

            leaveTypeComboBox.addItem(leaveType);
        }
    }


    // ==========================================
    // SUBMIT LEAVE
    // ==========================================

    private void submitLeave() {

        String startDate =
                startDateField
                        .getText()
                        .trim();

        String endDate =
                endDateField
                        .getText()
                        .trim();

        String reason =
                reasonArea
                        .getText()
                        .trim();

        // ==========================================
        // GET SELECTED LEAVE TYPE
        // ==========================================

        LeaveType selectedLeaveType =
                (LeaveType) leaveTypeComboBox
                        .getSelectedItem();

        if (selectedLeaveType == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a leave type.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        String leaveType =
                selectedLeaveType.getLeaveTypeName();


        // ==========================================
        // VALIDATE START DATE
        // ==========================================

        if (startDate.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter start date.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        // ==========================================
        // VALIDATE END DATE
        // ==========================================

        if (endDate.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter end date.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        // ==========================================
        // VALIDATE DATES
        // ==========================================

        LocalDate start;
        LocalDate end;

        try {

            start =
                    LocalDate.parse(startDate);

        } catch (DateTimeParseException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid start date.\n"
                            + "Use YYYY-MM-DD format.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        try {

            end =
                    LocalDate.parse(endDate);

        } catch (DateTimeParseException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid end date.\n"
                            + "Use YYYY-MM-DD format.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        // ==========================================
        // CHECK DATE ORDER
        // ==========================================

        if (end.isBefore(start)) {

            JOptionPane.showMessageDialog(
                    this,
                    "End date cannot be before start date.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        // ==========================================
        // CHECK OVERLAPPING LEAVE
        // ==========================================

        boolean overlapping =
                leaveService.hasOverlappingLeave(
                        employeeId,
                        startDate,
                        endDate
                );

        if (overlapping) {

            JOptionPane.showMessageDialog(
                    this,
                    "You already have a pending or approved "
                            + "leave for these dates.",
                    "Overlapping Leave",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        // ==========================================
        // VALIDATE REASON
        // ==========================================

        if (reason.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a reason.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        // ==========================================
        // CALCULATE REQUESTED DAYS
        // ==========================================

        long requestedDays =
                ChronoUnit.DAYS.between(
                        start,
                        end
                ) + 1;


        // ==========================================
        // CHECK LEAVE BALANCE
        // APPROVED + PENDING DAYS
        // ==========================================

        boolean enoughBalance =
                leaveService.hasEnoughLeaveBalance(
                        employeeId,
                        leaveType,
                        requestedDays
                );


        if (!enoughBalance) {

            int balance =
                    leaveService.getLeaveBalance(
                            employeeId,
                            leaveType
                    );

            int pendingDays =
                    leaveService.getPendingLeaveDays(
                            employeeId,
                            leaveType
                    );

            int availableForRequest =
                    Math.max(
                            balance - pendingDays,
                            0
                    );


            JOptionPane.showMessageDialog(
                    this,
                    "Insufficient leave balance.\n\n"
                            + "Leave Type: "
                            + leaveType
                            + "\n"
                            + "Available: "
                            + availableForRequest
                            + " days\n"
                            + "Requested: "
                            + requestedDays
                            + " days",
                    "Leave Balance",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        // ==========================================
        // CREATE LEAVE
        // ==========================================

        Leave leave =
                new Leave(
                        employeeId,
                        leaveType,
                        startDate,
                        endDate,
                        reason
                );


        // ==========================================
        // SAVE LEAVE
        // ==========================================

        boolean success =
                leaveService.addLeave(leave);


        // ==========================================
        // RESULT
        // ==========================================

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Leave applied successfully!\n"
                            + "Leave Type: "
                            + leaveType
                            + "\n"
                            + "Requested Days: "
                            + requestedDays
                            + "\n"
                            + "Status: PENDING",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to apply leave.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}