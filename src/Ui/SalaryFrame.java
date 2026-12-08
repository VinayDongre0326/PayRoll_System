package Ui;

import model.Employee;
import model.Salary;
import service.EmployeeService;
import service.SalaryService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class SalaryFrame extends JFrame {

    private SalaryService salaryService;
    private EmployeeService employeeService;

    private JComboBox<Employee> employeeComboBox;

    private JTextField basicSalaryField;
    private JTextField hraField;
    private JTextField allowancesField;
    private JTextField bonusField;

    private JTextField pfField;
    private JTextField taxField;
    private JTextField otherDeductionsField;

    private JTextField effectiveFromField;

    private JTable salaryTable;
    private DefaultTableModel tableModel;

    private int selectedSalaryId = -1;


    public SalaryFrame() {

        salaryService = new SalaryService();
        employeeService = new EmployeeService();

        setTitle("Salary Management");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        createUI();
        loadEmployees();
        loadSalaries();
    }


    // ==========================================
    // CREATE UI
    // ==========================================

    private void createUI() {

        JPanel mainPanel =
                new JPanel(new BorderLayout(10, 10));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        15, 15, 15, 15
                )
        );


        // ==========================================
        // TITLE
        // ==========================================

        JLabel titleLabel =
                new JLabel("Salary Management");

        titleLabel.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        26
                )
        );

        mainPanel.add(
                titleLabel,
                BorderLayout.NORTH
        );


        // ==========================================
        // FORM PANEL
        // ==========================================

        JPanel formPanel =
                new JPanel(
                        new GridBagLayout()
                );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(6, 8, 6, 8);

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        gbc.weightx = 1;


        // Employee

        gbc.gridx = 0;
        gbc.gridy = 0;

        formPanel.add(
                new JLabel("Employee:"),
                gbc
        );

        employeeComboBox =
                new JComboBox<>();

        gbc.gridx = 1;

        formPanel.add(
                employeeComboBox,
                gbc
        );


        // Basic Salary

        gbc.gridx = 2;

        formPanel.add(
                new JLabel("Basic Salary:"),
                gbc
        );

        basicSalaryField =
                new JTextField();

        gbc.gridx = 3;

        formPanel.add(
                basicSalaryField,
                gbc
        );


        // HRA

        gbc.gridx = 0;
        gbc.gridy = 1;

        formPanel.add(
                new JLabel("HRA:"),
                gbc
        );

        hraField =
                new JTextField();

        gbc.gridx = 1;

        formPanel.add(
                hraField,
                gbc
        );


        // Allowances

        gbc.gridx = 2;

        formPanel.add(
                new JLabel("Allowances:"),
                gbc
        );

        allowancesField =
                new JTextField();

        gbc.gridx = 3;

        formPanel.add(
                allowancesField,
                gbc
        );


        // Bonus

        gbc.gridx = 0;
        gbc.gridy = 2;

        formPanel.add(
                new JLabel("Bonus:"),
                gbc
        );

        bonusField =
                new JTextField();

        gbc.gridx = 1;

        formPanel.add(
                bonusField,
                gbc
        );


        // PF

        gbc.gridx = 2;

        formPanel.add(
                new JLabel("PF:"),
                gbc
        );

        pfField =
                new JTextField();

        gbc.gridx = 3;

        formPanel.add(
                pfField,
                gbc
        );


        // Tax

        gbc.gridx = 0;
        gbc.gridy = 3;

        formPanel.add(
                new JLabel("Tax:"),
                gbc
        );

        taxField =
                new JTextField();

        gbc.gridx = 1;

        formPanel.add(
                taxField,
                gbc
        );


        // Other Deductions

        gbc.gridx = 2;

        formPanel.add(
                new JLabel("Other Deductions:"),
                gbc
        );

        otherDeductionsField =
                new JTextField();

        gbc.gridx = 3;

        formPanel.add(
                otherDeductionsField,
                gbc
        );


        // Effective From

        gbc.gridx = 0;
        gbc.gridy = 4;

        formPanel.add(
                new JLabel("Effective From:"),
                gbc
        );

        effectiveFromField =
                new JTextField();

        gbc.gridx = 1;

        formPanel.add(
                effectiveFromField,
                gbc
        );


        mainPanel.add(
                formPanel,
                BorderLayout.CENTER
        );


        // ==========================================
        // BUTTON PANEL
        // ==========================================

        JPanel buttonPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.CENTER,
                                10,
                                10
                        )
                );

        JButton addButton =
                new JButton("Add Salary");

        JButton updateButton =
                new JButton("Update");

        JButton deleteButton =
                new JButton("Delete");

        JButton clearButton =
                new JButton("Clear");

        JButton refreshButton =
                new JButton("Refresh");


        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(refreshButton);


        mainPanel.add(
                buttonPanel,
                BorderLayout.SOUTH
        );


        // ==========================================
        // TABLE
        // ==========================================

        tableModel =
                new DefaultTableModel(
                        new String[]{
                                "Salary ID",
                                "Employee",
                                "Basic",
                                "HRA",
                                "Allowance",
                                "Bonus",
                                "PF",
                                "Tax",
                                "Other Deduction",
                                "Gross",
                                "Net",
                                "Effective From"
                        },
                        0
                ) {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column) {

                        return false;
                    }
                };


        salaryTable =
                new JTable(tableModel);

        salaryTable.setAutoCreateRowSorter(true);
        salaryTable.setRowHeight(25);
        salaryTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );


        JScrollPane tableScrollPane =
                new JScrollPane(salaryTable);


        // ==========================================
        // CENTER CONTAINER
        // ==========================================

        JPanel centerPanel =
                new JPanel(new BorderLayout(10, 10));

        centerPanel.add(
                formPanel,
                BorderLayout.NORTH
        );

        centerPanel.add(
                tableScrollPane,
                BorderLayout.CENTER
        );

        mainPanel.remove(formPanel);

        mainPanel.add(
                centerPanel,
                BorderLayout.CENTER
        );


        // ==========================================
        // BUTTON ACTIONS
        // ==========================================

        addButton.addActionListener(
                e -> addSalary()
        );

        updateButton.addActionListener(
                e -> updateSalary()
        );

        deleteButton.addActionListener(
                e -> deleteSalary()
        );

        clearButton.addActionListener(
                e -> clearForm()
        );

        refreshButton.addActionListener(
                e -> loadSalaries()
        );


        // ==========================================
        // TABLE ROW CLICK
        // ==========================================

        salaryTable.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()) {

                        loadSelectedSalary();
                    }
                });


        add(mainPanel);
    }


    // ==========================================
    // LOAD EMPLOYEES
    // ==========================================

    private void loadEmployees() {

        employeeComboBox.removeAllItems();

        List<Employee> employees =
                employeeService.getAllEmployees();

        for (Employee employee : employees) {

            if ("ACTIVE".equalsIgnoreCase(
                    employee.getStatus())) {

                employeeComboBox.addItem(employee);
            }
        }
    }


    // ==========================================
    // LOAD SALARIES
    // ==========================================

    private void loadSalaries() {

        tableModel.setRowCount(0);

        List<Salary> salaries =
                salaryService.getAllSalaries();

        for (Salary salary : salaries) {

            tableModel.addRow(
                    new Object[]{
                            salary.getSalaryId(),
                            salary.getEmployeeName(),
                            salary.getBasicSalary(),
                            salary.getHra(),
                            salary.getAllowances(),
                            salary.getBonus(),
                            salary.getPf(),
                            salary.getTax(),
                            salary.getOtherDeductions(),
                            salary.getGrossSalary(),
                            salary.getNetSalary(),
                            salary.getEffectiveFrom()
                    }
            );
        }
    }


    // ==========================================
    // ADD SALARY
    // ==========================================

    private void addSalary() {

        try {

            Employee employee =
                    (Employee) employeeComboBox
                            .getSelectedItem();

            if (employee == null) {

                showWarning(
                        "Please select an employee."
                );

                return;
            }


            double basic =
                    parseAmount(
                            basicSalaryField.getText()
                    );

            double hra =
                    parseOptionalAmount(
                            hraField.getText()
                    );

            double allowances =
                    parseOptionalAmount(
                            allowancesField.getText()
                    );

            double bonus =
                    parseOptionalAmount(
                            bonusField.getText()
                    );

            double pf =
                    parseOptionalAmount(
                            pfField.getText()
                    );

            double tax =
                    parseOptionalAmount(
                            taxField.getText()
                    );

            double otherDeductions =
                    parseOptionalAmount(
                            otherDeductionsField.getText()
                    );


            String effectiveFrom =
                    effectiveFromField
                            .getText()
                            .trim();


            if (!isValidDate(effectiveFrom)) {

                showWarning(
                        "Invalid effective date.\n"
                                + "Use YYYY-MM-DD format."
                );

                return;
            }


            Salary salary =
                    new Salary(
                            employee.getEmployeeId(),
                            basic,
                            hra,
                            allowances,
                            bonus,
                            pf,
                            tax,
                            otherDeductions,
                            effectiveFrom
                    );


            boolean success =
                    salaryService.addSalary(
                            salary
                    );


            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Salary added successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                clearForm();
                loadSalaries();

            } else {

                showError(
                        "Failed to add salary."
                );
            }

        } catch (NumberFormatException e) {

            showWarning(
                    "Please enter valid numeric salary values."
            );
        }
    }


    // ==========================================
    // UPDATE SALARY
    // ==========================================

    private void updateSalary() {

        if (selectedSalaryId <= 0) {

            showWarning(
                    "Please select a salary record first."
            );

            return;
        }


        try {

            Employee employee =
                    (Employee) employeeComboBox
                            .getSelectedItem();

            if (employee == null) {

                showWarning(
                        "Please select an employee."
                );

                return;
            }


            double basic =
                    parseAmount(
                            basicSalaryField.getText()
                    );

            double hra =
                    parseOptionalAmount(
                            hraField.getText()
                    );

            double allowances =
                    parseOptionalAmount(
                            allowancesField.getText()
                    );

            double bonus =
                    parseOptionalAmount(
                            bonusField.getText()
                    );

            double pf =
                    parseOptionalAmount(
                            pfField.getText()
                    );

            double tax =
                    parseOptionalAmount(
                            taxField.getText()
                    );

            double otherDeductions =
                    parseOptionalAmount(
                            otherDeductionsField.getText()
                    );


            String effectiveFrom =
                    effectiveFromField
                            .getText()
                            .trim();


            if (!isValidDate(effectiveFrom)) {

                showWarning(
                        "Invalid effective date.\n"
                                + "Use YYYY-MM-DD format."
                );

                return;
            }


            Salary salary =
                    new Salary(
                            employee.getEmployeeId(),
                            basic,
                            hra,
                            allowances,
                            bonus,
                            pf,
                            tax,
                            otherDeductions,
                            effectiveFrom
                    );

            salary.setSalaryId(
                    selectedSalaryId
            );


            boolean success =
                    salaryService.updateSalary(
                            salary
                    );


            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Salary updated successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                clearForm();
                loadSalaries();

            } else {

                showError(
                        "Failed to update salary."
                );
            }

        } catch (NumberFormatException e) {

            showWarning(
                    "Please enter valid numeric salary values."
            );
        }
    }


    // ==========================================
    // DELETE SALARY
    // ==========================================

    private void deleteSalary() {

        if (selectedSalaryId <= 0) {

            showWarning(
                    "Please select a salary record first."
            );

            return;
        }


        int choice =
                JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to delete "
                                + "this salary record?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );


        if (choice != JOptionPane.YES_OPTION) {
            return;
        }


        boolean success =
                salaryService.deleteSalary(
                        selectedSalaryId
                );


        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Salary deleted successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            clearForm();
            loadSalaries();

        } else {

            showError(
                    "Failed to delete salary."
            );
        }
    }


    // ==========================================
    // LOAD SELECTED SALARY
    // ==========================================

    private void loadSelectedSalary() {

        int selectedRow =
                salaryTable.getSelectedRow();

        if (selectedRow < 0) {
            return;
        }


        int modelRow =
                salaryTable.convertRowIndexToModel(
                        selectedRow
                );


        selectedSalaryId =
                Integer.parseInt(
                        tableModel
                                .getValueAt(
                                        modelRow,
                                        0
                                )
                                .toString()
                );


        Salary salary =
                salaryService.getSalaryById(
                        selectedSalaryId
                );


        if (salary == null) {
            return;
        }


        selectEmployee(
                salary.getEmployeeId()
        );


        basicSalaryField.setText(
                String.valueOf(
                        salary.getBasicSalary()
                )
        );

        hraField.setText(
                String.valueOf(
                        salary.getHra()
                )
        );

        allowancesField.setText(
                String.valueOf(
                        salary.getAllowances()
                )
        );

        bonusField.setText(
                String.valueOf(
                        salary.getBonus()
                )
        );

        pfField.setText(
                String.valueOf(
                        salary.getPf()
                )
        );

        taxField.setText(
                String.valueOf(
                        salary.getTax()
                )
        );

        otherDeductionsField.setText(
                String.valueOf(
                        salary.getOtherDeductions()
                )
        );

        effectiveFromField.setText(
                salary.getEffectiveFrom()
        );
    }


    // ==========================================
    // SELECT EMPLOYEE
    // ==========================================

    private void selectEmployee(int employeeId) {

        for (int i = 0;
             i < employeeComboBox.getItemCount();
             i++) {

            Employee employee =
                    employeeComboBox.getItemAt(i);

            if (employee.getEmployeeId()
                    == employeeId) {

                employeeComboBox
                        .setSelectedIndex(i);

                return;
            }
        }
    }


    // ==========================================
    // CLEAR FORM
    // ==========================================

    private void clearForm() {

        selectedSalaryId = -1;

        employeeComboBox.setSelectedIndex(
                employeeComboBox.getItemCount() > 0
                        ? 0
                        : -1
        );

        basicSalaryField.setText("");
        hraField.setText("");
        allowancesField.setText("");
        bonusField.setText("");
        pfField.setText("");
        taxField.setText("");
        otherDeductionsField.setText("");
        effectiveFromField.setText("");

        salaryTable.clearSelection();
    }


    // ==========================================
    // PARSE REQUIRED AMOUNT
    // ==========================================

    private double parseAmount(String text)
            throws NumberFormatException {

        if (text == null ||
                text.trim().isEmpty()) {

            throw new NumberFormatException();
        }

        double value =
                Double.parseDouble(
                        text.trim()
                );

        if (value <= 0) {

            throw new NumberFormatException();
        }

        return value;
    }


    // ==========================================
    // PARSE OPTIONAL AMOUNT
    // ==========================================

    private double parseOptionalAmount(String text)
            throws NumberFormatException {

        if (text == null ||
                text.trim().isEmpty()) {

            return 0;
        }

        double value =
                Double.parseDouble(
                        text.trim()
                );

        if (value < 0) {

            throw new NumberFormatException();
        }

        return value;
    }


    // ==========================================
    // VALIDATE DATE
    // ==========================================

    private boolean isValidDate(String date) {

        if (date == null ||
                date.trim().isEmpty()) {

            return false;
        }

        try {

            LocalDate.parse(date);

            return true;

        } catch (DateTimeParseException e) {

            return false;
        }
    }


    // ==========================================
    // WARNING MESSAGE
    // ==========================================

    private void showWarning(String message) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "Validation",
                JOptionPane.WARNING_MESSAGE
        );
    }


    // ==========================================
    // ERROR MESSAGE
    // ==========================================

    private void showError(String message) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}