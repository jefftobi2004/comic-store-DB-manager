import org.mindrot.jbcrypt.BCrypt;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class ComicBookSignup extends JFrame {

    private JTextField nameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JTextField ageField;
    private JTextField phoneField;
    private JTextField addressField;

    private JButton backButton;
    private JButton signUpButton;

    public ComicBookSignup() {
        setTitle("Comic Book Store - Register");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(600, 500);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(27, 153, 139));
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel titleLabel = new JLabel("Sign Up Form");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));
        mainPanel.add(titleLabel);

        JPanel formPanel = new JPanel(new GridLayout(7, 2, 20, 20));
        formPanel.setBackground(new Color(27, 153, 139));

        Font labelFont = new Font("SansSerif", Font.PLAIN, 16);
        Font fieldFont = new Font("SansSerif", Font.PLAIN, 14);

        // Name
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setFont(labelFont);
        nameLabel.setForeground(Color.WHITE);
        nameField = new JTextField();
        nameField.setFont(fieldFont);

        // Email
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(labelFont);
        emailLabel.setForeground(Color.WHITE);
        emailField = new JTextField();
        emailField.setFont(fieldFont);

        // Password
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(labelFont);
        passwordLabel.setForeground(Color.WHITE);
        passwordField = new JPasswordField();
        passwordField.setFont(fieldFont);

        // Age
        JLabel ageLabel = new JLabel("Age:");
        ageLabel.setFont(labelFont);
        ageLabel.setForeground(Color.WHITE);
        ageField = new JTextField();
        ageField.setFont(fieldFont);

        // Phone Number
        JLabel phoneLabel = new JLabel("Phone Number:");
        phoneLabel.setFont(labelFont);
        phoneLabel.setForeground(Color.WHITE);
        phoneField = new JTextField();
        phoneField.setFont(fieldFont);

        // Address
        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setFont(labelFont);
        addressLabel.setForeground(Color.WHITE);
        addressField = new JTextField();
        addressField.setFont(fieldFont);

        //Buttons
        backButton = new JButton("Back to Login");
        backButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        backButton.setForeground(new Color(27, 153, 139));
        backButton.setBackground(Color.WHITE);
        backButton.setFocusPainted(false);

        signUpButton = new JButton("Sign Up");
        signUpButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        signUpButton.setForeground(Color.WHITE);
        signUpButton.setBackground(new Color(27, 153, 139));
        signUpButton.setFocusPainted(false);

        formPanel.add(nameLabel);       formPanel.add(nameField);
        formPanel.add(emailLabel);      formPanel.add(emailField);
        formPanel.add(ageLabel);        formPanel.add(ageField);
        formPanel.add(phoneLabel);      formPanel.add(phoneField);
        formPanel.add(addressLabel);    formPanel.add(addressField);
        formPanel.add(passwordLabel);   formPanel.add(passwordField);
        formPanel.add(backButton);      formPanel.add(signUpButton);

        mainPanel.add(formPanel);

        add(mainPanel);
        setVisible(true);

        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                ComicBookLogin LoginForm = new ComicBookLogin();
            }
        });

        signUpButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                signupClient();
            }
        });
    }

    private void signupClient() {
        String name = nameField.getText();
        String email = emailField.getText();
        String password = String.valueOf(passwordField.getPassword());
        String age = ageField.getText();
        int parsedAge = Integer.parseInt(age);
        String phone = phoneField.getText();
        String address = addressField.getText();

        if(name.isEmpty() || email.isEmpty() || password.isEmpty() ||
                age.isEmpty() || phone.isEmpty() || address.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields !");
            return;
        }

        if(checkExistingEmail(email)) {
            JOptionPane.showMessageDialog(this, "This email is already registered !");
            return;
        }

        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$")) {
            JOptionPane.showMessageDialog(this, "Invalid email format!");
            return;
        }

        if (password.length() < 6) {
            JOptionPane.showMessageDialog(this, "Password should be at least 6 characters long.");
            return;
        }

        registerClientData(name, email, password, parsedAge, phone, address);

    }

    private void registerClientData(String name, String email, String password, int age, String phone, String address) {
        final String DB_URL = "jdbc:mysql://localhost:3306/comic_books";
        final String DB_user = "root";
        final String DB_password = "rebel2004";

        String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());

        try {
            Connection conn = DriverManager.getConnection(DB_URL, DB_user, DB_password);
            String sql = "INSERT INTO clients (name, email, password, age, phone_number, address) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement preparedStatement = conn.prepareStatement(sql);

            preparedStatement.setString(1, name);
            preparedStatement.setString(2, email);
            preparedStatement.setString(3, hashedPassword);
            preparedStatement.setInt(4, age);
            preparedStatement.setString(5, phone);
            preparedStatement.setString(6, address);

            int rowsInserted = preparedStatement.executeUpdate();

            if (rowsInserted > 0) {
                JOptionPane.showMessageDialog(this, "Registration successful!");
            } else {
                JOptionPane.showMessageDialog(this, "Registration failed. Please try again !");
            }

            preparedStatement.close();
            conn.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    private boolean checkExistingEmail(String email) {
        final String DB_URL = "jdbc:mysql://localhost:3306/comic_books";
        final String DB_user = "root";
        final String DB_password = "rebel2004";
        boolean result = false;

        try {
            Connection conn = DriverManager.getConnection(DB_URL, DB_user, DB_password);
            String sql = "SELECT * FROM clients WHERE email = ?";
            PreparedStatement preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setString(1, email);

            ResultSet resultSet = preparedStatement.executeQuery();

            if(resultSet.next()) { result = true; }

            resultSet.close();
            preparedStatement.close();
            conn.close();

            return result;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        new ComicBookSignup();
    }
}
