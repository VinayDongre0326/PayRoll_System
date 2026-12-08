package Ui;

import model.User;

import javax.swing.*;
import java.awt.*;

import service.EmployeeService;
import service.AttendanceService;
import service.LeaveService;
import service.PayrollService;

public class DashboardFrame extends JFrame {

    private User loggedInUser;

    private EmployeeService employeeService;
    private AttendanceService attendanceService;
    private LeaveService leaveService;
    private PayrollService payrollService;


    public DashboardFrame(User user) {

        this.loggedInUser = user;

        employeeService = new EmployeeService();
        attendanceService = new AttendanceService();
        leaveService = new LeaveService();
        payrollService = new PayrollService();


        // ==========================================
        // FRAME SETTINGS
        // ==========================================

        setTitle("Payroll Management System");
        setSize(1100, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        // ==========================================
        // MAIN PANEL
        // ==========================================

        JPanel mainPanel =
                new JPanel(new BorderLayout());


        // ==========================================
        // SIDEBAR
        // ==========================================

        JPanel sidebar =
                new JPanel();

        sidebar.setLayout(
                new BoxLayout(
                        sidebar,
                        BoxLayout.Y_AXIS
                )
        );

        sidebar.setPreferredSize(
                new Dimension(220, 650)
        );

        sidebar.setBackground(
                new Color(30, 60, 114)
        );


        // ==========================================
        // LOGO
        // ==========================================

        JLabel logoLabel =
                new JLabel("PAYROLL");

        logoLabel.setForeground(Color.WHITE);

        logoLabel.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        24
                )
        );

        logoLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        sidebar.add(
                Box.createVerticalStrut(30)
        );

        sidebar.add(logoLabel);

        sidebar.add(
                Box.createVerticalStrut(40)
        );


        // ==========================================
        // DASHBOARD BUTTON
        // ==========================================

        JButton dashboardButton =
                new JButton("Dashboard");

        sidebar.add(dashboardButton);


        // ==========================================
        // ROLE-BASED MENU
        // ==========================================

        if (loggedInUser.getRole().equals("ADMIN")) {

            // ======================================
            // EMPLOYEES
            // ======================================

            JButton employeeButton =
                    new JButton("Employees");

            employeeButton.addActionListener(e -> {

                EmployeeFrame employeeFrame =
                        new EmployeeFrame();

                employeeFrame.setVisible(true);
            });


            // ======================================
            // DEPARTMENTS
            // ======================================

            JButton departmentButton =
                    new JButton("Departments");

            departmentButton.addActionListener(e -> {

                DepartmentFrame departmentFrame =
                        new DepartmentFrame();

                departmentFrame.setVisible(true);
            });


            // ======================================
            // ATTENDANCE
            // ======================================

            JButton attendanceButton =
                    new JButton("Attendance");

            attendanceButton.addActionListener(e -> {

                AttendanceFrame attendanceFrame =
                        new AttendanceFrame();

                attendanceFrame.setVisible(true);
            });


            // ======================================
            // LEAVE MANAGEMENT
            // ======================================

            JButton leaveButton =
                    new JButton("Leave");

            leaveButton.addActionListener(e -> {

                LeaveFrame leaveFrame =
                        new LeaveFrame();

                leaveFrame.setVisible(true);
            });


            // ======================================
            // SALARY
            // ======================================

            JButton salaryButton =
                    new JButton("Salary");

            salaryButton.addActionListener(e -> {

                SalaryFrame salaryFrame =
                        new SalaryFrame();

                salaryFrame.setVisible(true);
            });

// PAYROLL
// ======================================

            JButton payrollButton =
                    new JButton("Payroll");

            payrollButton.addActionListener(e -> {

                PayrollFrame payrollFrame =
                        new PayrollFrame();

                payrollFrame.setVisible(true);
            });


            // ======================================
            // REPORTS
            // ======================================

            JButton reportsButton =
                    new JButton("Reports");


            // ======================================
            // ADD ADMIN BUTTONS
            // ======================================

            sidebar.add(employeeButton);
            sidebar.add(departmentButton);
            sidebar.add(attendanceButton);
            sidebar.add(leaveButton);
            sidebar.add(salaryButton);
            sidebar.add(payrollButton);
            sidebar.add(reportsButton);


        } else {

            // ==========================================
            // EMPLOYEE MENU
            // ==========================================

            JButton profileButton =
                    new JButton("My Profile");


            JButton attendanceButton =
                    new JButton("My Attendance");


            JButton leaveButton =
                    new JButton("My Leave");


            JButton payslipButton =
                    new JButton("My Payslip");


            // ==========================================
            // MY LEAVE
            // ==========================================

            leaveButton.addActionListener(e -> {

                ApplyLeaveFrame applyLeaveFrame =
                        new ApplyLeaveFrame(
                                loggedInUser.getEmployeeId()
                        );

                applyLeaveFrame.setVisible(true);
            });


            // ==========================================
            // ADD EMPLOYEE BUTTONS
            // ==========================================

            sidebar.add(profileButton);
            sidebar.add(attendanceButton);
            sidebar.add(leaveButton);
            sidebar.add(payslipButton);
        }


        // ==========================================
        // LOGOUT
        // ==========================================

        JButton logoutButton =
                new JButton("Logout");

        logoutButton.addActionListener(e -> {

            int result =
                    JOptionPane.showConfirmDialog(
                            this,
                            "Are you sure you want to logout?",
                            "Logout",
                            JOptionPane.YES_NO_OPTION
                    );

            if (result ==
                    JOptionPane.YES_OPTION) {

                dispose();

                LoginFrame loginFrame =
                        new LoginFrame();

                loginFrame.setVisible(true);
            }
        });


        sidebar.add(
                Box.createVerticalGlue()
        );

        sidebar.add(logoutButton);

        sidebar.add(
                Box.createVerticalStrut(30)
        );


        // ==========================================
        // CONTENT PANEL
        // ==========================================

        JPanel contentPanel =
                new JPanel(new BorderLayout());


        // ==========================================
        // WELCOME LABEL
        // ==========================================

        JLabel welcomeLabel =
                new JLabel(
                        "Welcome, "
                                + loggedInUser.getUsername()
                                + " | "
                                + loggedInUser.getRole()
                );

        welcomeLabel.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        24
                )
        );

        welcomeLabel.setBorder(
                BorderFactory.createEmptyBorder(
                        25,
                        30,
                        25,
                        30
                )
        );

        contentPanel.add(
                welcomeLabel,
                BorderLayout.NORTH
        );


        // ==========================================
        // DASHBOARD CARDS
        // ==========================================

        JPanel cardsPanel =
                new JPanel(
                        new GridLayout(
                                1,
                                4,
                                15,
                                15
                        )
                );

        cardsPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        10,
                        30,
                        20,
                        30
                )
        );


        // ==========================================
        // EMPLOYEE CARD
        // ==========================================

        int employeeCount =
                employeeService.getEmployeeCount();

        JPanel employeeCard =
                createCard(
                        "Total Employees",
                        String.valueOf(employeeCount)
                );


        // ==========================================
        // ATTENDANCE CARD
        // ==========================================

        int presentToday =
                attendanceService.getPresentTodayCount();

        JPanel attendanceCard =
                createCard(
                        "Present Today",
                        String.valueOf(presentToday)
                );


        // ==========================================
        // LEAVE CARD
        // ==========================================

        int pendingLeaves =
                leaveService.getPendingLeaveCount();

        JPanel leaveCard =
                createCard(
                        "Pending Leaves",
                        String.valueOf(pendingLeaves)
                );


        // ==========================================
        // PAYROLL CARD
        // ==========================================

        double currentPayroll =
                payrollService.getCurrentPayroll();

        JPanel payrollCard =
                createCard(
                        "Current Payroll",
                        "₹" + String.format(
                                "%.2f",
                                currentPayroll
                        )
                );


        cardsPanel.add(employeeCard);
        cardsPanel.add(attendanceCard);
        cardsPanel.add(leaveCard);
        cardsPanel.add(payrollCard);


        contentPanel.add(
                cardsPanel,
                BorderLayout.CENTER
        );


        // ==========================================
        // ROLE MESSAGE
        // ==========================================

        JLabel messageLabel;

        if (loggedInUser.getRole().equals("ADMIN")) {

            messageLabel =
                    new JLabel(
                            "Admin Dashboard"
                    );

        } else {

            messageLabel =
                    new JLabel(
                            "Employee Dashboard"
                    );
        }


        messageLabel.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        30
                )
        );

        messageLabel.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        contentPanel.add(
                messageLabel,
                BorderLayout.SOUTH
        );


        // ==========================================
        // ADD PANELS
        // ==========================================

        mainPanel.add(
                sidebar,
                BorderLayout.WEST
        );

        mainPanel.add(
                contentPanel,
                BorderLayout.CENTER
        );


        // ==========================================
        // ADD MAIN PANEL
        // ==========================================

        add(mainPanel);
    }


    // ==========================================
    // CREATE DASHBOARD CARD
    // ==========================================

    private JPanel createCard(
            String title,
            String value
    ) {

        JPanel card =
                new JPanel();

        card.setLayout(
                new BoxLayout(
                        card,
                        BoxLayout.Y_AXIS
                )
        );

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(220, 220, 220)
                        ),
                        BorderFactory.createEmptyBorder(
                                20,
                                20,
                                20,
                                20
                        )
                )
        );


        // ==========================================
        // TITLE
        // ==========================================

        JLabel titleLabel =
                new JLabel(title);

        titleLabel.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        14
                )
        );

        titleLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );


        // ==========================================
        // VALUE
        // ==========================================

        JLabel valueLabel =
                new JLabel(value);

        valueLabel.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        28
                )
        );

        valueLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );


        // ==========================================
        // ADD COMPONENTS
        // ==========================================

        card.add(titleLabel);

        card.add(
                Box.createVerticalStrut(12)
        );

        card.add(valueLabel);


        return card;
    }
}