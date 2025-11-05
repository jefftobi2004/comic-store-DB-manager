import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class ComicBookMenu extends JFrame {

    public ComicBookMenu() {
        setTitle("Comic Book Store - Menu");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setResizable(false);

        Color primaryGreen = new Color(27, 153, 139);
        Font titleFont = new Font("SansSerif", Font.BOLD, 26);
        Font buttonFont = new Font("SansSerif", Font.BOLD, 16);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);

        JLabel titleLabel = new JLabel("Welcome, " + UserSession.getName() + "!", JLabel.CENTER);
        titleLabel.setFont(titleFont);
        titleLabel.setForeground(primaryGreen);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(30, 0, 30, 0));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(4, 1, 20, 20));
        centerPanel.setBackground(Color.WHITE);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(50, 200, 50, 200));

        JButton orderComicsButton = new JButton("Order Comics");
        JButton myAccountButton = new JButton("My Account");
        JButton switchAccountButton = new JButton("Switch Account");
        JButton quitButton = new JButton("Quit");

        JButton[] menuButtons = {orderComicsButton, myAccountButton, switchAccountButton, quitButton};
        for (JButton button : menuButtons) {
            button.setFont(buttonFont);
            button.setBackground(primaryGreen);
            button.setForeground(Color.WHITE);
            button.setFocusPainted(false);
            centerPanel.add(button);
        }

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(Color.WHITE);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton adminButton = new JButton("Admin Section");
        adminButton.setFont(new Font("SansSerif", Font.PLAIN, 12));
        adminButton.setForeground(primaryGreen);
        adminButton.setBackground(Color.WHITE);
        adminButton.setFocusPainted(false);
        adminButton.setBorder(BorderFactory.createLineBorder(primaryGreen));

        bottomPanel.add(adminButton, BorderLayout.EAST);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);

        adminButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new AdminInterface();
            }
        });

        orderComicsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new ComicBookOrder();
            }
        });

        myAccountButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                displayInformation(UserSession.getClientId());
            }
        });

        switchAccountButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new ComicBookLogin();
            }
        });

        quitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }

    private void displayInformation(int clientId) {
        final String DB_URL = "jdbc:mysql://localhost:3306/comic_books";
        final String DB_user = "root";
        final String DB_password = "rebel2004";

        try (
                Connection conn = DriverManager.getConnection(DB_URL, DB_user, DB_password);
                PreparedStatement stmt = conn.prepareStatement(
                        "SELECT name, email, age, phone_number, fidelity_points, address FROM clients WHERE id_client = ?"
                )
        ) {
            stmt.setInt(1, clientId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String name = rs.getString("name");
                String email = rs.getString("email");
                int age = rs.getInt("age");
                String phone = rs.getString("phone_number");
                int points = rs.getInt("fidelity_points");
                String address = rs.getString("address");

                JFrame infoFrame = new JFrame("My Account Information");
                infoFrame.setSize(400, 250);
                infoFrame.setLocationRelativeTo(null);
                infoFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                infoFrame.setLayout(new GridLayout(6, 1, 10, 10));

                infoFrame.add(new JLabel("Name: " + name));
                infoFrame.add(new JLabel("Email: " + email));
                infoFrame.add(new JLabel("Age: " + age));
                infoFrame.add(new JLabel("Phone Number: " + phone));
                infoFrame.add(new JLabel("Fidelity Points: " + points));
                infoFrame.add(new JLabel("Address: " + address));

                infoFrame.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(null, "Client not found.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new ComicBookMenu();
    }
}
