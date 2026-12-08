package Ui;

import model.Employee;
import service.EmployeeService;

import javax.swing.*;
import java.awt.*;

public class UpdateEmployeeDialog extends JDialog {

    private JTextField firstNameField;
    private JTextField lastNameField;
    private JTextField emailField;
    private JTextField phoneField;
    private JTextField addressField;
    private JTextField genderField;
    private JTextField dobField;
    private JTextField joiningDateField;
    private JTextField designationField;
    private JTextField departmentIdField;
    private JTextField statusField;

    private EmployeeService employeeService;
    private Employee employee;

    public UpdateEmployeeDialog(JFrame parent, Employee employee) {

        super(parent, "Update Employee", true);

        this.employee = employee;
        employeeService = new EmployeeService();

        setSize(500, 650);
        setLocationRelativeTo(parent);

        JPanel panel = new JPanel(
                new GridLayout(12, 2, 10, 10)
        );

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        20, 20, 20, 20
                )
        );

        firstNameField = new JTextField(employee.getFirstName());
        lastNameField = new JTextField(employee.getLastName());
        emailField = new JTextField(employee.getEmail());
        phoneField = new JTextField(employee.getPhone());
        addressField = new JTextField(employee.getAddress());
        genderField = new JTextField(employee.getGender());
        dobField = new JTextField(employee.getDateOfBirth());
        joiningDateField = new JTextField(employee.getJoiningDate());
        designationField = new JTextField(employee.getDesignation());
        departmentIdField =
                new JTextField(
                        String.valueOf(employee.getDepartmentId())
                );
        statusField = new JTextField(employee.getStatus());

        panel.add(new JLabel("First Name:"));
        panel.add(firstNameField);

        panel.add(new JLabel("Last Name:"));
        panel.add(lastNameField);

        panel.add(new JLabel("Email:"));
        panel.add(emailField);

        panel.add(new JLabel("Phone:"));
        panel.add(phoneField);

        panel.add(new JLabel("Address:"));
        panel.add(addressField);

        panel.add(new JLabel("Gender:"));
        panel.add(genderField);

        panel.add(new JLabel("Date of Birth:"));
        panel.add(dobField);

        panel.add(new JLabel("Joining Date:"));
        panel.add(joiningDateField);

        panel.add(new JLabel("Designation:"));
        panel.add(designationField);

        panel.add(new JLabel("Department ID:"));
        panel.add(departmentIdField);

        panel.add(new JLabel("Status:"));
        panel.add(statusField);

        JButton updateButton =
                new JButton("Update Employee");

        panel.add(new JLabel(""));
        panel.add(updateButton);

        add(panel);

        updateButton.addActionListener(
                e -> updateEmployee()
        );
    }

    private void updateEmployee() {

        int departmentId;

        try {

            departmentId = Integer.parseInt(
                    departmentIdField.getText()
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Department ID must be a number.",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        employee.setFirstName(
                firstNameField.getText()
        );

        employee.setLastName(
                lastNameField.getText()
        );

        employee.setEmail(
                emailField.getText()
        );

        employee.setPhone(
                phoneField.getText()
        );

        employee.setAddress(
                addressField.getText()
        );

        employee.setGender(
                genderField.getText()
        );

        employee.setDateOfBirth(
                dobField.getText()
        );

        employee.setJoiningDate(
                joiningDateField.getText()
        );

        employee.setDesignation(
                designationField.getText()
        );

        employee.setDepartmentId(
                departmentId
        );

        employee.setStatus(
                statusField.getText()
        );

        boolean success =
                employeeService.updateEmployee(employee);

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Employee updated successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to update employee.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}