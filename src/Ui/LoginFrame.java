package Ui;

import javax.swing.*;
import java.awt.*;
import model.User;
import service.AuthService;
import com.formdev.flatlaf.FlatLightLaf;
public class LoginFrame extends JFrame {

    public LoginFrame() {

        setTitle("Employee Payroll Management System");
        setSize(900, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Main panel
        JPanel mainPanel = new JPanel(new GridLayout(1, 2));

        // =================================================
        // LEFT PANEL
        // =================================================

        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(new Color(30, 60, 114));
        leftPanel.setBorder(
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );
        leftPanel.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 30));
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel("PAYROLL");

        JLabel subtitleLabel =
                new JLabel("MANAGEMENT SYSTEM");

        JLabel descriptionLabel =
                new JLabel(
                        "<html><div style='text-align: center;'>" +
                                "Manage employees, attendance,<br>" +
                                "salary and payroll easily." +
                                "</div></html>"
                );

        descriptionLabel.setPreferredSize(new Dimension(350, 60));
        descriptionLabel.setMaximumSize(new Dimension(350, 60));
        descriptionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        titleLabel.setFont(
                new Font("SansSerif", Font.BOLD, 32)
        );

        subtitleLabel.setFont(
                new Font("SansSerif", Font.BOLD, 20)
        );

        descriptionLabel.setFont(
                new Font("SansSerif", Font.PLAIN, 15)
        );
        descriptionLabel.setForeground(Color.WHITE);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitleLabel.setForeground(Color.WHITE);

        leftPanel.add(Box.createVerticalGlue());
        leftPanel.add(titleLabel);
        leftPanel.add(Box.createVerticalStrut(10));
        leftPanel.add(subtitleLabel);
        leftPanel.add(Box.createVerticalStrut(30));
        leftPanel.add(descriptionLabel);
        leftPanel.add(Box.createVerticalGlue());


        // =================================================
        // RIGHT PANEL
        // =================================================

        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setBorder(
                BorderFactory.createEmptyBorder(40, 50, 40, 50)
        );
        JLabel welcomeLabel =
                new JLabel("Welcome Back!");
        welcomeLabel.setFont(
                new Font("SansSerif", Font.BOLD, 28)
        );

        welcomeLabel.setForeground(
                new Color(30, 60, 114)
        );
        JLabel loginLabel =
                new JLabel("Login to your account");

        welcomeLabel.setFont(
                new Font("SansSerif", Font.BOLD, 28)
        );

        loginLabel.setFont(
                new Font("SansSerif", Font.PLAIN, 15)
        );

        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginLabel.setAlignmentX(Component.CENTER_ALIGNMENT);


        // =========================
        // USERNAME
        // =========================

        JLabel usernameLabel =
                new JLabel("Username");

        JTextField usernameField =
                new JTextField();

        usernameField.putClientProperty(
                "JTextField.placeholderText",
                "Enter username"
        );

        usernameField.setMaximumSize(
                new Dimension(300, 40)
        );

        usernameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        usernameField.setAlignmentX(Component.CENTER_ALIGNMENT);


        // =========================
        // PASSWORD
        // =========================

        JLabel passwordLabel =
                new JLabel("Password");

        JPasswordField passwordField =
                new JPasswordField();

        passwordField.putClientProperty(
                "JTextField.placeholderText",
                "Enter password"
        );

        passwordField.setMaximumSize(
                new Dimension(300, 40)
        );

        passwordLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        passwordField.setAlignmentX(Component.CENTER_ALIGNMENT);


        // =========================
        // LOGIN BUTTON
        // =========================

        JButton loginButton =
                new JButton("LOGIN");
        loginButton.setFont(
                new Font("SansSerif", Font.BOLD, 15)
        );

        loginButton.setPreferredSize(
                new Dimension(300, 45)
        );

        loginButton.setMaximumSize(
                new Dimension(300, 45)
        );
        AuthService authService = new AuthService();
        loginButton.setMaximumSize(
                new Dimension(300, 45)
        );

        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginButton.addActionListener(e -> {

            String username =
                    usernameField.getText().trim();

            String password =
                    new String(passwordField.getPassword());

            User user =
                    authService.login(username, password);

            if (user != null) {

                if (user.getRole().equals("ADMIN")) {

                    DashboardFrame dashboard =
                            new DashboardFrame(user);

                    dashboard.setVisible(true);

                } else if (user.getRole().equals("EMPLOYEE")) {

                    DashboardFrame dashboard =
                            new DashboardFrame(user);

                    dashboard.setVisible(true);

                }

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid username or password.",
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        // =========================
        // ADD COMPONENTS
        // =========================

        rightPanel.add(Box.createVerticalGlue());

        rightPanel.add(welcomeLabel);
        rightPanel.add(Box.createVerticalStrut(8));
        rightPanel.add(loginLabel);

        rightPanel.add(Box.createVerticalStrut(35));

        rightPanel.add(usernameLabel);
        rightPanel.add(Box.createVerticalStrut(8));
        rightPanel.add(usernameField);

        rightPanel.add(Box.createVerticalStrut(20));

        rightPanel.add(passwordLabel);
        rightPanel.add(Box.createVerticalStrut(8));
        rightPanel.add(passwordField);

        rightPanel.add(Box.createVerticalStrut(30));

        rightPanel.add(loginButton);

        rightPanel.add(Box.createVerticalGlue());


        // Add both panels
        mainPanel.add(leftPanel);
        mainPanel.add(rightPanel);

        add(mainPanel);
    }


    // =================================================
    // MAIN METHOD
    // =================================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {
                UIManager.setLookAndFeel(
                        new FlatLightLaf()
                );
            } catch (Exception e) {
                e.printStackTrace();
            }

            LoginFrame loginFrame =
                    new LoginFrame();

            loginFrame.setVisible(true);
        });
    }
}