package Ui;

import model.Employee;
import service.EmployeeService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class EmployeeFrame extends JFrame {

    private EmployeeService employeeService;

    private JTable employeeTable;

    private DefaultTableModel tableModel;

    private JTextField searchField;
    private JButton searchButton;


    public EmployeeFrame() {

        // ==========================================
        // FRAME SETTINGS
        // ==========================================

        setTitle("Employee Management");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);


        // ==========================================
        // CREATE SERVICE
        // ==========================================

        employeeService = new EmployeeService();


        // ==========================================
        // MAIN PANEL
        // ==========================================

        JPanel mainPanel =
                new JPanel(new BorderLayout());


        // ==========================================
        // HEADER
        // ==========================================

        JLabel titleLabel =
                new JLabel("Employee Management");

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


        // ==========================================
        // SEARCH PANEL
        // ==========================================

        JPanel searchPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT
                        )
                );

        searchField =
                new JTextField(20);

        searchButton =
                new JButton("Search");

        searchPanel.add(
                new JLabel("Search:")
        );

        searchPanel.add(searchField);

        searchPanel.add(searchButton);


        // ==========================================
        // TOP PANEL
        // ==========================================

        JPanel topPanel =
                new JPanel(new BorderLayout());

        topPanel.add(
                titleLabel,
                BorderLayout.WEST
        );

        topPanel.add(
                searchPanel,
                BorderLayout.EAST
        );

        mainPanel.add(
                topPanel,
                BorderLayout.NORTH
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


        // ==========================================
        // ADD BUTTON
        // ==========================================

        JButton addButton =
                new JButton("Add Employee");

        addButton.addActionListener(e -> {

            AddEmployeeDialog dialog =
                    new AddEmployeeDialog(this);

            dialog.setVisible(true);

            loadEmployees();
        });


        // ==========================================
        // UPDATE BUTTON
        // ==========================================

        JButton updateButton =
                new JButton("Update");

        updateButton.addActionListener(e -> {

            int selectedRow =
                    employeeTable.getSelectedRow();

            if (selectedRow == -1) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select an employee first.",
                        "No Employee Selected",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }


            // Convert view row to model row
            int modelRow =
                    employeeTable.convertRowIndexToModel(
                            selectedRow
                    );

            int employeeId =
                    (int) employeeTable.getModel()
                            .getValueAt(modelRow, 0);


            Employee employee =
                    employeeService.getEmployeeById(
                            employeeId
                    );

            if (employee == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Employee not found.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }


            UpdateEmployeeDialog dialog =
                    new UpdateEmployeeDialog(
                            this,
                            employee
                    );

            dialog.setVisible(true);

            loadEmployees();
        });


        // ==========================================
        // DELETE BUTTON
        // ==========================================

        JButton deleteButton =
                new JButton("Delete");

        deleteButton.addActionListener(e -> {

            int selectedRow =
                    employeeTable.getSelectedRow();

            if (selectedRow == -1) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select an employee first.",
                        "No Employee Selected",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }


            // Convert view row to model row
            int modelRow =
                    employeeTable.convertRowIndexToModel(
                            selectedRow
                    );

            int employeeId =
                    (int) employeeTable.getModel()
                            .getValueAt(modelRow, 0);

            String employeeName =
                    employeeTable.getModel()
                            .getValueAt(modelRow, 1)
                            .toString();


            int choice =
                    JOptionPane.showConfirmDialog(
                            this,
                            "Are you sure you want to delete "
                                    + employeeName + "?",
                            "Confirm Delete",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.WARNING_MESSAGE
                    );


            if (choice != JOptionPane.YES_OPTION) {
                return;
            }


            boolean success =
                    employeeService.deleteEmployee(
                            employeeId
                    );


            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Employee deleted successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                loadEmployees();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to delete employee.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });


        // ==========================================
        // REFRESH BUTTON
        // ==========================================

        JButton refreshButton =
                new JButton("Refresh");

        refreshButton.addActionListener(e -> {

            searchField.setText("");

            loadEmployees();
        });


        // ==========================================
        // ADD BUTTONS TO PANEL
        // ==========================================

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);


        mainPanel.add(
                buttonPanel,
                BorderLayout.SOUTH
        );


        // ==========================================
        // TABLE COLUMNS
        // ==========================================

        String[] columns = {

                "ID",
                "First Name",
                "Last Name",
                "Email",
                "Phone",
                "Designation",
                "Department",
                "Status"
        };


        // ==========================================
        // TABLE MODEL
        // ==========================================

        tableModel =
                new DefaultTableModel(columns, 0) {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column
                    ) {
                        return false;
                    }
                };


        // ==========================================
        // CREATE TABLE
        // ==========================================

        employeeTable =
                new JTable(tableModel);


        employeeTable.setRowHeight(30);

        employeeTable.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        14
                )
        );


        employeeTable.getTableHeader().setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        14
                )
        );


        employeeTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );


        // Enable sorting
        employeeTable.setAutoCreateRowSorter(true);


        // ==========================================
        // SCROLL PANE
        // ==========================================

        JScrollPane scrollPane =
                new JScrollPane(employeeTable);


        mainPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );


        // ==========================================
        // ADD MAIN PANEL
        // ==========================================

        add(mainPanel);


        // ==========================================
        // SEARCH ACTION
        // ==========================================

        searchButton.addActionListener(e -> {

            searchEmployees();

        });


        // Press ENTER to search
        searchField.addActionListener(e -> {

            searchEmployees();

        });


        // ==========================================
        // LOAD EMPLOYEES
        // ==========================================

        loadEmployees();
    }


    // ==========================================
    // LOAD ALL EMPLOYEES
    // ==========================================

    private void loadEmployees() {

        tableModel.setRowCount(0);

        List<Employee> employees =
                employeeService.getAllEmployees();


        for (Employee employee : employees) {

            Object[] row = {

                    employee.getEmployeeId(),

                    employee.getFirstName(),

                    employee.getLastName(),

                    employee.getEmail(),

                    employee.getPhone(),

                    employee.getDesignation(),

                    employee.getDepartmentId(),

                    employee.getStatus()
            };


            tableModel.addRow(row);
        }
    }


    // ==========================================
    // SEARCH EMPLOYEES
    // ==========================================

    private void searchEmployees() {

        String searchText =
                searchField.getText()
                        .trim()
                        .toLowerCase();


        tableModel.setRowCount(0);


        List<Employee> employees =
                employeeService.getAllEmployees();


        for (Employee employee : employees) {

            String firstName =
                    employee.getFirstName() == null
                            ? ""
                            : employee.getFirstName()
                            .toLowerCase();


            String lastName =
                    employee.getLastName() == null
                            ? ""
                            : employee.getLastName()
                            .toLowerCase();


            String email =
                    employee.getEmail() == null
                            ? ""
                            : employee.getEmail()
                            .toLowerCase();


            if (firstName.contains(searchText)
                    || lastName.contains(searchText)
                    || email.contains(searchText)) {


                Object[] row = {

                        employee.getEmployeeId(),

                        employee.getFirstName(),

                        employee.getLastName(),

                        employee.getEmail(),

                        employee.getPhone(),

                        employee.getDesignation(),

                        employee.getDepartmentId(),

                        employee.getStatus()
                };


                tableModel.addRow(row);
            }
        }
    }
}