package Ui;

import model.Employee;
import model.Payroll;
import service.EmployeeService;
import service.PayrollService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

public class PayrollFrame extends JFrame {

    private JComboBox<Object> employeeComboBox;
    private JTextField monthField;
    private JComboBox<String> statusComboBox;

    private JTable payrollTable;
    private DefaultTableModel tableModel;

    private final EmployeeService employeeService;
    private final PayrollService payrollService;

    public PayrollFrame() {

        employeeService = new EmployeeService();
        payrollService = new PayrollService();

        setTitle("Payroll Management");
        setSize(1250, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initializeUI();
        loadEmployees();
        loadPayrolls();
    }

    private void initializeUI() {

        JPanel mainPanel =
                new JPanel(new BorderLayout(15, 15));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        15, 15, 15, 15
                )
        );

        // =================================================
        // TOP PANEL
        // =================================================

        JPanel inputPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.LEFT,
                                10,
                                10
                        )
                );

        // =================================================
        // EMPLOYEE
        // =================================================

        JLabel employeeLabel =
                new JLabel("Employee:");

        employeeComboBox =
                new JComboBox<>();

        employeeComboBox.setPreferredSize(
                new Dimension(210, 30)
        );

        // =================================================
        // MONTH
        // =================================================

        JLabel monthLabel =
                new JLabel("Month:");

        monthField =
                new JTextField();

        monthField.setPreferredSize(
                new Dimension(110, 30)
        );

        monthField.setToolTipText(
                "Format: YYYY-MM"
        );

        // =================================================
        // STATUS
        // =================================================

        JLabel statusLabel =
                new JLabel("Status:");

        statusComboBox =
                new JComboBox<>(
                        new String[]{
                                "All Status",
                                "PENDING",
                                "PAID"
                        }
                );

        statusComboBox.setPreferredSize(
                new Dimension(120, 30)
        );

        // =================================================
        // BUTTONS
        // =================================================

        JButton searchButton =
                new JButton("Search");

        JButton refreshButton =
                new JButton("Refresh");

        JButton generateButton =
                new JButton("Generate Payroll");

        JButton paidButton =
                new JButton("Mark as Paid");

        JButton payslipButton =
                new JButton("View Payslip");

        // =================================================
        // ADD COMPONENTS
        // =================================================

        inputPanel.add(employeeLabel);
        inputPanel.add(employeeComboBox);

        inputPanel.add(monthLabel);
        inputPanel.add(monthField);

        inputPanel.add(statusLabel);
        inputPanel.add(statusComboBox);

        inputPanel.add(searchButton);
        inputPanel.add(refreshButton);

        inputPanel.add(generateButton);
        inputPanel.add(paidButton);
        inputPanel.add(payslipButton);

        // =================================================
        // TABLE
        // =================================================

        String[] columns = {
                "Payroll ID",
                "Employee",
                "Month",
                "Working Days",
                "Present Days",
                "Gross Salary",
                "Deduction",
                "Net Salary",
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

        payrollTable =
                new JTable(tableModel);

        payrollTable.setRowHeight(28);

        payrollTable.setAutoCreateRowSorter(true);

        JScrollPane scrollPane =
                new JScrollPane(payrollTable);

        // =================================================
        // BUTTON ACTIONS
        // =================================================

        searchButton.addActionListener(
                e -> searchPayrolls()
        );

        refreshButton.addActionListener(
                e -> {

                    monthField.setText("");

                    employeeComboBox.setSelectedIndex(0);

                    statusComboBox.setSelectedIndex(0);

                    loadPayrolls();
                }
        );

        generateButton.addActionListener(
                e -> generatePayroll()
        );

        paidButton.addActionListener(
                e -> markPayrollAsPaid()
        );

        payslipButton.addActionListener(
                e -> viewPayslip()
        );

        // =================================================
        // ADD COMPONENTS TO FRAME
        // =================================================

        mainPanel.add(
                inputPanel,
                BorderLayout.NORTH
        );

        mainPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );

        add(mainPanel);
    }

    // =====================================================
    // LOAD EMPLOYEES
    // =====================================================

    private void loadEmployees() {

        employeeComboBox.removeAllItems();

        // First option
        employeeComboBox.addItem(
                "All Employees"
        );

        List<Employee> employees =
                employeeService.getAllEmployees();

        for (Employee employee : employees) {

            if ("ACTIVE".equalsIgnoreCase(
                    employee.getStatus()
            )) {

                employeeComboBox.addItem(
                        employee
                );
            }
        }
    }

    // =====================================================
    // SEARCH PAYROLL
    // =====================================================

    private void searchPayrolls() {

        Object selectedItem =
                employeeComboBox.getSelectedItem();

        String month =
                monthField.getText().trim();

        String selectedStatus =
                String.valueOf(
                        statusComboBox.getSelectedItem()
                );

        // =================================================
        // VALIDATE MONTH
        // =================================================

        if (!month.isEmpty()
                && !isValidMonth(month)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid month in YYYY-MM format.\n"
                            + "Example: 2026-09",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // =================================================
        // GET EMPLOYEE ID
        // =================================================

        int employeeId = 0;

        if (selectedItem instanceof Employee) {

            Employee selectedEmployee =
                    (Employee) selectedItem;

            employeeId =
                    selectedEmployee.getEmployeeId();
        }

        // =================================================
        // SEARCH THROUGH SERVICE
        // =================================================

        List<Payroll> payrollList =
                payrollService.searchPayrolls(
                        employeeId,
                        month,
                        selectedStatus
                );

        // =================================================
        // UPDATE TABLE
        // =================================================

        tableModel.setRowCount(0);

        for (Payroll payroll : payrollList) {

            addPayrollToTable(payroll);
        }

        // =================================================
        // NO RESULTS
        // =================================================

        if (payrollList.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "No payroll records found.",
                    "Search Result",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    // =====================================================
    // GENERATE PAYROLL
    // =====================================================

    private void generatePayroll() {

        Employee selectedEmployee = null;

        Object selectedItem =
                employeeComboBox.getSelectedItem();

        if (selectedItem instanceof Employee) {

            selectedEmployee =
                    (Employee) selectedItem;
        }

        String month =
                monthField.getText().trim();

        // =================================================
        // EMPLOYEE VALIDATION
        // =================================================

        if (selectedEmployee == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an employee.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // =================================================
        // MONTH VALIDATION
        // =================================================

        if (!isValidMonth(month)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid month in YYYY-MM format.\n"
                            + "Example: 2026-09",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // =================================================
        // GENERATE
        // =================================================

        Payroll payroll =
                payrollService.generatePayroll(
                        selectedEmployee.getEmployeeId(),
                        month
                );

        // =================================================
        // SUCCESS
        // =================================================

        if (payroll != null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Payroll generated successfully!\n\n"
                            + "Employee: "
                            + selectedEmployee
                            + "\n"
                            + "Month: "
                            + month
                            + "\n"
                            + "Working Days: "
                            + payroll.getWorkingDays()
                            + "\n"
                            + "Present Days: "
                            + payroll.getPresentDays()
                            + "\n"
                            + "Gross Salary: ₹"
                            + payroll.getGrossSalary()
                            + "\n"
                            + "Total Deduction: ₹"
                            + payroll.getTotalDeduction()
                            + "\n"
                            + "Net Salary: ₹"
                            + payroll.getNetSalary(),
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            loadPayrolls();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Payroll generation failed.\n\n"
                            + "Possible reasons:\n"
                            + "- Payroll already exists\n"
                            + "- No salary found\n"
                            + "- No attendance found",
                    "Payroll Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =====================================================
    // MARK PAYROLL AS PAID
    // =====================================================

    private void markPayrollAsPaid() {

        int selectedRow =
                payrollTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a payroll record.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int modelRow =
                payrollTable.convertRowIndexToModel(
                        selectedRow
                );

        int payrollId =
                (int) tableModel.getValueAt(
                        modelRow,
                        0
                );

        String status =
                String.valueOf(
                        tableModel.getValueAt(
                                modelRow,
                                8
                        )
                );

        // =================================================
        // ALREADY PAID
        // =================================================

        if ("PAID".equalsIgnoreCase(status)) {

            JOptionPane.showMessageDialog(
                    this,
                    "This payroll is already marked as PAID.",
                    "Information",
                    JOptionPane.INFORMATION_MESSAGE
            );

            return;
        }

        // =================================================
        // CONFIRM PAYMENT
        // =================================================

        int result =
                JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to mark this payroll as PAID?",
                        "Confirm Payment",
                        JOptionPane.YES_NO_OPTION
                );

        if (result != JOptionPane.YES_OPTION) {
            return;
        }

        // =================================================
        // UPDATE STATUS
        // =================================================

        boolean success =
                payrollService.updatePaymentStatus(
                        payrollId,
                        "PAID"
                );

        // =================================================
        // RESULT
        // =================================================

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Payroll marked as PAID successfully.",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            loadPayrolls();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to update payment status.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =====================================================
    // VIEW PAYSLIP
    // =====================================================

    private void viewPayslip() {

        int selectedRow =
                payrollTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a payroll record.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int modelRow =
                payrollTable.convertRowIndexToModel(
                        selectedRow
                );

        int payrollId =
                (int) tableModel.getValueAt(
                        modelRow,
                        0
                );

        // =================================================
        // GET PAYROLL
        // =================================================

        Payroll payroll =
                payrollService.getPayrollById(
                        payrollId
                );

        if (payroll == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load payroll details.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        // =================================================
        // OPEN PAYSLIP
        // =================================================

        PayslipFrame payslipFrame =
                new PayslipFrame(payroll);

        payslipFrame.setVisible(true);
    }

    // =====================================================
    // LOAD ALL PAYROLLS
    // =====================================================

    private void loadPayrolls() {

        tableModel.setRowCount(0);

        List<Payroll> payrollList =
                payrollService.getAllPayrolls();

        for (Payroll payroll : payrollList) {

            addPayrollToTable(payroll);
        }
    }

    // =====================================================
    // ADD PAYROLL TO TABLE
    // =====================================================

    private void addPayrollToTable(
            Payroll payroll
    ) {

        tableModel.addRow(
                new Object[]{
                        payroll.getPayrollId(),
                        payroll.getEmployeeName(),
                        payroll.getPayrollMonth(),
                        payroll.getWorkingDays(),
                        payroll.getPresentDays(),
                        "₹" + payroll.getGrossSalary(),
                        "₹" + payroll.getTotalDeduction(),
                        "₹" + payroll.getNetSalary(),
                        payroll.getPaymentStatus()
                }
        );
    }

    // =====================================================
    // VALIDATE MONTH
    // =====================================================

    private boolean isValidMonth(String month) {

        if (month == null || month.trim().isEmpty()) {
            return false;
        }

        try {

            YearMonth.parse(
                    month,
                    DateTimeFormatter.ofPattern("yyyy-MM")
            );

            return true;

        } catch (DateTimeParseException e) {

            return false;
        }
    }

    // =====================================================
    // MAIN METHOD
    // =====================================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            PayrollFrame frame =
                    new PayrollFrame();

            frame.setVisible(true);
        });
    }
}