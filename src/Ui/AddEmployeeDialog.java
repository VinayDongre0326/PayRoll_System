package Ui;

import model.Employee;
import service.EmployeeService;

import javax.swing.*;
import java.awt.*;

public class AddEmployeeDialog extends JDialog {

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

    private EmployeeService employeeService;

    public AddEmployeeDialog(JFrame parent) {

        super(parent, "Add Employee", true);

        employeeService = new EmployeeService();

        setSize(500, 600);
        setLocationRelativeTo(parent);

        JPanel panel = new JPanel(new GridLayout(11, 2, 10, 10));

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        20, 20, 20, 20
                )
        );

        firstNameField = new JTextField();
        lastNameField = new JTextField();
        emailField = new JTextField();
        phoneField = new JTextField();
        addressField = new JTextField();
        genderField = new JTextField();
        dobField = new JTextField();
        joiningDateField = new JTextField();
        designationField = new JTextField();
        departmentIdField = new JTextField();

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

        JButton saveButton = new JButton("Save Employee");

        panel.add(new JLabel(""));
        panel.add(saveButton);

        add(panel);

        saveButton.addActionListener(e -> saveEmployee());
    }

    private void saveEmployee() {

        String firstName = firstNameField.getText();
        String lastName = lastNameField.getText();
        String email = emailField.getText();
        String phone = phoneField.getText();
        String address = addressField.getText();
        String gender = genderField.getText();
        String dob = dobField.getText();
        String joiningDate = joiningDateField.getText();
        String designation = designationField.getText();

        int departmentId;

        try {

            departmentId =
                    Integer.parseInt(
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

        Employee employee = new Employee(
                firstName,
                lastName,
                email,
                phone,
                address,
                gender,
                dob,
                joiningDate,
                designation,
                departmentId
        );

        boolean success =
                employeeService.addEmployee(employee);

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Employee added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to add employee.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}