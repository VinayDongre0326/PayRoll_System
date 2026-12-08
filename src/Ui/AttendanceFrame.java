package Ui;

import model.Attendance;
import model.Employee;
import service.AttendanceService;
import service.EmployeeService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class AttendanceFrame extends JFrame {

    private AttendanceService attendanceService;
    private EmployeeService employeeService;

    private JTable attendanceTable;
    private DefaultTableModel tableModel;

    public AttendanceFrame() {

        // ==========================================
        // FRAME SETTINGS
        // ==========================================

        setTitle("Attendance Management");
        setSize(800, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);


        // ==========================================
        // SERVICES
        // ==========================================

        attendanceService = new AttendanceService();
        employeeService = new EmployeeService();


        // ==========================================
        // MAIN PANEL
        // ==========================================

        JPanel mainPanel = new JPanel(new BorderLayout());


        // ==========================================
        // TITLE
        // ==========================================

        JLabel titleLabel =
                new JLabel("Attendance Management");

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
        // TABLE
        // ==========================================

        String[] columns = {
                "Attendance ID",
                "Employee Name",
                "Date",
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


        attendanceTable =
                new JTable(tableModel);

        attendanceTable.setRowHeight(30);

        attendanceTable.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        14
                )
        );

        attendanceTable.getTableHeader()
                .setFont(
                        new Font(
                                "SansSerif",
                                Font.BOLD,
                                14
                        )
                );

        attendanceTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        attendanceTable.setAutoCreateRowSorter(
                true
        );


        JScrollPane scrollPane =
                new JScrollPane(
                        attendanceTable
                );

        mainPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );


        // ==========================================
        // BUTTON PANEL
        // ==========================================

        JPanel buttonPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.LEFT
                        )
                );

        JButton markButton =
                new JButton("Mark Attendance");

        JButton refreshButton =
                new JButton("Refresh");

        buttonPanel.add(markButton);
        buttonPanel.add(refreshButton);

        mainPanel.add(
                buttonPanel,
                BorderLayout.SOUTH
        );


        // ==========================================
        // MARK ATTENDANCE
        // ==========================================

        markButton.addActionListener(e -> {

            // Get employees
            List<Employee> employees =
                    employeeService.getAllEmployees();


            if (employees.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "No employees found.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }


            // Employee dropdown
            JComboBox<Employee>
                    employeeComboBox =
                    new JComboBox<>();


            for (Employee employee :
                    employees) {

                employeeComboBox.addItem(
                        employee
                );
            }


            // Date field
            JTextField dateField =
                    new JTextField();


            // Status dropdown
            JComboBox<String>
                    statusComboBox =
                    new JComboBox<>(
                            new String[]{
                                    "PRESENT",
                                    "ABSENT"
                            }
                    );


            // Form panel
            JPanel formPanel =
                    new JPanel(
                            new GridLayout(
                                    3,
                                    2,
                                    10,
                                    10
                            )
                    );


            formPanel.add(
                    new JLabel("Employee:")
            );

            formPanel.add(
                    employeeComboBox
            );


            formPanel.add(
                    new JLabel(
                            "Date (YYYY-MM-DD):"
                    )
            );

            formPanel.add(
                    dateField
            );


            formPanel.add(
                    new JLabel("Status:")
            );

            formPanel.add(
                    statusComboBox
            );


            // Show dialog
            int result =
                    JOptionPane.showConfirmDialog(
                            this,
                            formPanel,
                            "Mark Attendance",
                            JOptionPane.OK_CANCEL_OPTION,
                            JOptionPane.PLAIN_MESSAGE
                    );


            if (result !=
                    JOptionPane.OK_OPTION) {

                return;
            }


            // ==========================================
            // VALIDATE EMPLOYEE
            // ==========================================

            Employee selectedEmployee =
                    (Employee)
                            employeeComboBox
                                    .getSelectedItem();


            if (selectedEmployee == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select an employee.",
                        "Validation Error",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }


            // Get employee ID
            int employeeId =
                    selectedEmployee
                            .getEmployeeId();


            // ==========================================
            // VALIDATE DATE
            // ==========================================

            String date =
                    dateField
                            .getText()
                            .trim();


            if (date.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter attendance date.",
                        "Validation Error",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }


            // Check actual date
            try {

                LocalDate.parse(date);

            } catch (DateTimeParseException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid date.\n" +
                                "Please use YYYY-MM-DD format.",
                        "Validation Error",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }


            // ==========================================
            // GET STATUS
            // ==========================================

            String status =
                    statusComboBox
                            .getSelectedItem()
                            .toString();


            // ==========================================
            // CREATE ATTENDANCE OBJECT
            // ==========================================

            Attendance attendance =
                    new Attendance(
                            employeeId,
                            date,
                            status
                    );


            // ==========================================
            // SAVE ATTENDANCE
            // ==========================================

            boolean success =
                    attendanceService
                            .markAttendance(
                                    attendance
                            );


            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Attendance marked successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                loadAttendance();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to mark attendance.\n" +
                                "Attendance may already exist for this employee and date.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });


        // ==========================================
        // REFRESH
        // ==========================================

        refreshButton.addActionListener(e -> {

            loadAttendance();

        });


        // ==========================================
        // ADD MAIN PANEL
        // ==========================================

        add(mainPanel);


        // ==========================================
        // INITIAL LOAD
        // ==========================================

        loadAttendance();
    }


    // ==========================================
    // LOAD ATTENDANCE
    // ==========================================

    private void loadAttendance() {

        tableModel.setRowCount(0);

        List<Attendance> attendanceList =
                attendanceService.getAllAttendance();

        for (Attendance attendance :
                attendanceList) {

            Object[] row = {

                    attendance.getAttendanceId(),

                    attendance.getEmployeeName(),

                    attendance.getAttendanceDate(),

                    attendance.getStatus()
            };

            tableModel.addRow(row);
        }
    }
}