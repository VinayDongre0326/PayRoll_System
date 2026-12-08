package Ui;

import model.Department;
import service.DepartmentService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DepartmentFrame extends JFrame {

    private DepartmentService departmentService;

    private JTable departmentTable;

    private DefaultTableModel tableModel;


    public DepartmentFrame() {

        // ==========================================
        // FRAME SETTINGS
        // ==========================================

        setTitle("Department Management");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);


        // ==========================================
        // SERVICE
        // ==========================================

        departmentService =
                new DepartmentService();


        // ==========================================
        // MAIN PANEL
        // ==========================================

        JPanel mainPanel =
                new JPanel(new BorderLayout());


        // ==========================================
        // TITLE
        // ==========================================

        JLabel titleLabel =
                new JLabel("Department Management");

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
                "ID",
                "Department Name"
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


        departmentTable =
                new JTable(tableModel);


        departmentTable.setRowHeight(30);

        departmentTable.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        14
                )
        );


        departmentTable.getTableHeader()
                .setFont(
                        new Font(
                                "SansSerif",
                                Font.BOLD,
                                14
                        )
                );


        departmentTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );


        departmentTable.setAutoCreateRowSorter(true);


        JScrollPane scrollPane =
                new JScrollPane(
                        departmentTable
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


        JButton addButton =
                new JButton("Add Department");

        JButton updateButton =
                new JButton("Update");

        JButton deleteButton =
                new JButton("Delete");

        JButton refreshButton =
                new JButton("Refresh");


        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);


        mainPanel.add(
                buttonPanel,
                BorderLayout.SOUTH
        );


        // ==========================================
        // ADD DEPARTMENT
        // ==========================================

        addButton.addActionListener(e -> {

            String departmentName =
                    JOptionPane.showInputDialog(
                            this,
                            "Enter department name:",
                            "Add Department",
                            JOptionPane.PLAIN_MESSAGE
                    );


            if (departmentName == null) {
                return;
            }


            departmentName =
                    departmentName.trim();


            if (departmentName.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Department name is required.",
                        "Validation Error",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }


            Department department =
                    new Department(
                            departmentName
                    );


            boolean success =
                    departmentService.addDepartment(
                            department
                    );


            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Department added successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                loadDepartments();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to add department.\n"
                                + "The department may already exist.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });


        // ==========================================
        // UPDATE DEPARTMENT
        // ==========================================

        updateButton.addActionListener(e -> {

            int selectedRow =
                    departmentTable.getSelectedRow();


            if (selectedRow == -1) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select a department first.",
                        "No Department Selected",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }


            int modelRow =
                    departmentTable
                            .convertRowIndexToModel(
                                    selectedRow
                            );


            int departmentId =
                    (int) departmentTable
                            .getModel()
                            .getValueAt(
                                    modelRow,
                                    0
                            );


            String oldName =
                    departmentTable
                            .getModel()
                            .getValueAt(
                                    modelRow,
                                    1
                            )
                            .toString();


            String newName =
                    JOptionPane.showInputDialog(
                            this,
                            "Enter new department name:",
                            oldName
                    );


            if (newName == null) {
                return;
            }


            newName =
                    newName.trim();


            if (newName.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Department name is required.",
                        "Validation Error",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }


            Department department =
                    new Department(
                            departmentId,
                            newName
                    );


            boolean success =
                    departmentService.updateDepartment(
                            department
                    );


            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Department updated successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                loadDepartments();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to update department.\n"
                                + "The department name may already exist.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });


        // ==========================================
        // DELETE DEPARTMENT
        // ==========================================

        deleteButton.addActionListener(e -> {

            int selectedRow =
                    departmentTable.getSelectedRow();


            if (selectedRow == -1) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select a department first.",
                        "No Department Selected",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }


            int modelRow =
                    departmentTable
                            .convertRowIndexToModel(
                                    selectedRow
                            );


            int departmentId =
                    (int) departmentTable
                            .getModel()
                            .getValueAt(
                                    modelRow,
                                    0
                            );


            String departmentName =
                    departmentTable
                            .getModel()
                            .getValueAt(
                                    modelRow,
                                    1
                            )
                            .toString();


            int choice =
                    JOptionPane.showConfirmDialog(
                            this,
                            "Are you sure you want to delete "
                                    + departmentName + "?",
                            "Confirm Delete",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.WARNING_MESSAGE
                    );


            if (choice != JOptionPane.YES_OPTION) {
                return;
            }


            boolean success =
                    departmentService.deleteDepartment(
                            departmentId
                    );


            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Department deleted successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                loadDepartments();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Department cannot be deleted.\n"
                                + "Employees may be assigned to it.",
                        "Delete Failed",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });


        // ==========================================
        // REFRESH
        // ==========================================

        refreshButton.addActionListener(e -> {

            loadDepartments();

        });


        // ==========================================
        // ADD MAIN PANEL
        // ==========================================

        add(mainPanel);


        // ==========================================
        // INITIAL LOAD
        // ==========================================

        loadDepartments();
    }


    // ==========================================
    // LOAD DEPARTMENTS
    // ==========================================

    private void loadDepartments() {

        tableModel.setRowCount(0);


        List<Department> departments =
                departmentService
                        .getAllDepartments();


        for (Department department :
                departments) {

            Object[] row = {

                    department.getDepartmentId(),

                    department.getDepartmentName()
            };


            tableModel.addRow(row);
        }
    }
}