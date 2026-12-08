package Ui;

import model.Payroll;
import model.Salary;
import service.SalaryService;

import javax.swing.*;
import java.awt.*;
import java.awt.print.PrinterException;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class PayslipFrame extends JFrame {

    private final Payroll payroll;
    private final Salary salary;

    private JTextArea payslipArea;

    private final SalaryService salaryService;

    public PayslipFrame(Payroll payroll) {

        this.payroll = payroll;

        salaryService = new SalaryService();

        // Get salary details for this employee
        List<Salary> salaryList =
                salaryService.getSalariesByEmployeeId(
                        payroll.getEmployeeId()
                );

        if (salaryList == null || salaryList.isEmpty()) {

            JOptionPane.showMessageDialog(
                    null,
                    "Salary details not found for this employee.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );

            salary = null;

        } else {

            // Latest salary record
            salary = salaryList.get(0);
        }

        setTitle("Employee Payslip");

        setSize(750, 700);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        initializeUI();
    }

    // =====================================================
    // INITIALIZE UI
    // =====================================================

    private void initializeUI() {

        JPanel mainPanel =
                new JPanel(new BorderLayout(10, 10));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        25,
                        20,
                        25
                )
        );

        // =================================================
        // HEADER
        // =================================================

        JLabel titleLabel =
                new JLabel("EMPLOYEE PAYSLIP");

        titleLabel.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        26
                )
        );

        titleLabel.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        mainPanel.add(
                titleLabel,
                BorderLayout.NORTH
        );

        // =================================================
        // PAYSLIP AREA
        // =================================================

        payslipArea =
                new JTextArea();

        payslipArea.setEditable(false);

        payslipArea.setFont(
                new Font(
                        "Monospaced",
                        Font.PLAIN,
                        14
                )
        );

        payslipArea.setMargin(
                new Insets(
                        15,
                        15,
                        15,
                        15
                )
        );

        payslipArea.setText(
                createPayslipText()
        );

        JScrollPane scrollPane =
                new JScrollPane(payslipArea);

        mainPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );

        // =================================================
        // BUTTON PANEL
        // =================================================

        JButton printButton =
                new JButton("Print Payslip");

        JButton saveButton =
                new JButton("Save Payslip");

        JButton closeButton =
                new JButton("Close");

        // ---------------- PRINT ----------------

        printButton.addActionListener(
                e -> printPayslip()
        );

        // ---------------- SAVE ----------------

        saveButton.addActionListener(
                e -> savePayslip()
        );

        // ---------------- CLOSE ----------------

        closeButton.addActionListener(
                e -> dispose()
        );

        JPanel buttonPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT,
                                10,
                                5
                        )
                );

        buttonPanel.add(printButton);

        buttonPanel.add(saveButton);

        buttonPanel.add(closeButton);

        mainPanel.add(
                buttonPanel,
                BorderLayout.SOUTH
        );

        add(mainPanel);
    }

    // =====================================================
    // CREATE PAYSLIP TEXT
    // =====================================================

    private String createPayslipText() {

        StringBuilder payslip =
                new StringBuilder();

        payslip.append(
                "====================================================\n"
        );

        payslip.append(
                "                  EMPLOYEE PAYSLIP\n"
        );

        payslip.append(
                "====================================================\n\n"
        );

        // =================================================
        // EMPLOYEE DETAILS
        // =================================================

        payslip.append(
                String.format(
                        "%-25s : %s%n",
                        "Employee",
                        payroll.getEmployeeName()
                )
        );

        payslip.append(
                String.format(
                        "%-25s : %s%n",
                        "Payroll Month",
                        payroll.getPayrollMonth()
                )
        );

        payslip.append(
                String.format(
                        "%-25s : %d%n",
                        "Working Days",
                        payroll.getWorkingDays()
                )
        );

        payslip.append(
                String.format(
                        "%-25s : %d%n",
                        "Present Days",
                        payroll.getPresentDays()
                )
        );

        payslip.append(
                String.format(
                        "%-25s : %s%n",
                        "Payment Status",
                        payroll.getPaymentStatus()
                )
        );

        payslip.append(
                "\n"
        );

        // =================================================
        // IF SALARY NOT FOUND
        // =================================================

        if (salary == null) {

            payslip.append(
                    "Salary details are not available.\n"
            );

            return payslip.toString();
        }

        // =================================================
        // EARNINGS
        // =================================================

        payslip.append(
                "----------------------------------------------------\n"
        );

        payslip.append(
                "                       EARNINGS\n"
        );

        payslip.append(
                "----------------------------------------------------\n"
        );

        payslip.append(
                String.format(
                        "%-25s : ₹%.2f%n",
                        "Basic Salary",
                        salary.getBasicSalary()
                )
        );

        payslip.append(
                String.format(
                        "%-25s : ₹%.2f%n",
                        "HRA",
                        salary.getHra()
                )
        );

        payslip.append(
                String.format(
                        "%-25s : ₹%.2f%n",
                        "Allowances",
                        salary.getAllowances()
                )
        );

        payslip.append(
                String.format(
                        "%-25s : ₹%.2f%n",
                        "Bonus",
                        salary.getBonus()
                )
        );

        payslip.append(
                String.format(
                        "%-25s : ₹%.2f%n",
                        "Gross Salary",
                        payroll.getGrossSalary()
                )
        );

        // =================================================
        // DEDUCTIONS
        // =================================================

        payslip.append(
                "\n"
        );

        payslip.append(
                "----------------------------------------------------\n"
        );

        payslip.append(
                "                      DEDUCTIONS\n"
        );

        payslip.append(
                "----------------------------------------------------\n"
        );

        payslip.append(
                String.format(
                        "%-25s : ₹%.2f%n",
                        "PF",
                        salary.getPf()
                )
        );

        payslip.append(
                String.format(
                        "%-25s : ₹%.2f%n",
                        "Tax",
                        salary.getTax()
                )
        );

        payslip.append(
                String.format(
                        "%-25s : ₹%.2f%n",
                        "Other Deduction",
                        salary.getOtherDeductions()
                )
        );

        payslip.append(
                String.format(
                        "%-25s : ₹%.2f%n",
                        "Total Deduction",
                        payroll.getTotalDeduction()
                )
        );

        // =================================================
        // NET SALARY
        // =================================================

        payslip.append(
                "\n"
        );

        payslip.append(
                "====================================================\n"
        );

        payslip.append(
                String.format(
                        "%-25s : ₹%.2f%n",
                        "NET SALARY",
                        payroll.getNetSalary()
                )
        );

        payslip.append(
                "====================================================\n"
        );

        payslip.append(
                "\n"
        );

        payslip.append(
                "This is a computer-generated payslip.\n"
        );

        return payslip.toString();
    }

    // =====================================================
    // PRINT PAYSLIP
    // =====================================================

    private void printPayslip() {

        try {

            boolean complete =
                    payslipArea.print();

            if (complete) {

                JOptionPane.showMessageDialog(
                        this,
                        "Payslip sent to printer successfully.",
                        "Print",
                        JOptionPane.INFORMATION_MESSAGE
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Printing was cancelled.",
                        "Print",
                        JOptionPane.WARNING_MESSAGE
                );
            }

        } catch (PrinterException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to print payslip.\n"
                            + e.getMessage(),
                    "Print Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =====================================================
    // SAVE PAYSLIP
    // =====================================================

    private void savePayslip() {

        JFileChooser fileChooser =
                new JFileChooser();

        fileChooser.setDialogTitle(
                "Save Payslip"
        );

        fileChooser.setSelectedFile(
                new File(
                        "Payslip_"
                                + payroll.getEmployeeName()
                                + "_"
                                + payroll.getPayrollMonth()
                                + ".txt"
                )
        );

        int result =
                fileChooser.showSaveDialog(this);

        if (result != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File file =
                fileChooser.getSelectedFile();

        try (FileWriter writer =
                     new FileWriter(file)) {

            writer.write(
                    payslipArea.getText()
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Payslip saved successfully.",
                    "Save Payslip",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to save payslip.\n"
                            + e.getMessage(),
                    "Save Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}