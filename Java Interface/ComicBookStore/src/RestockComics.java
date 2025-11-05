import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class RestockComics extends JFrame {
    private JTextField comicIdField, quantityField;
    private JButton restockButton;

    public RestockComics() {
        setTitle("Restock Comics");
        setSize(300, 200);
        setLayout(new GridLayout(3, 2, 10, 10));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel comicIdLabel = new JLabel("Comic ID:");
        comicIdField = new JTextField();

        JLabel quantityLabel = new JLabel("Quantity to Add:");
        quantityField = new JTextField();

        restockButton = new JButton("Restock");

        add(comicIdLabel); add(comicIdField);
        add(quantityLabel); add(quantityField);
        add(new JLabel()); add(restockButton);

        restockButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                restockComic();
            }
        });

        setVisible(true);
    }

    private void restockComic() {
        String DB_URL = "jdbc:mysql://localhost:3306/comic_books";
        String DB_user = "root";
        String DB_password = "rebel2004";

        int comicId, quantity;

        try {
            comicId = Integer.parseInt(comicIdField.getText().trim());
            quantity = Integer.parseInt(quantityField.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numeric values.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (
                Connection conn = DriverManager.getConnection(DB_URL, DB_user, DB_password);
                CallableStatement cs = conn.prepareCall("{CALL UpdateStockByComic(?, ?, ?)}")
        ) {
            cs.setInt(1, comicId);
            cs.setInt(2, quantity);
            cs.registerOutParameter(3, Types.VARCHAR);

            cs.execute();

            String message = cs.getString(3);

            if (message.startsWith("Stoc actualizat")) {
                try (PreparedStatement stmt = conn.prepareStatement("SELECT stock FROM comics WHERE id_comic = ?")) {
                    stmt.setInt(1, comicId);
                    ResultSet rs = stmt.executeQuery();
                    if (rs.next()) {
                        int newStock = rs.getInt("stock");
                        JOptionPane.showMessageDialog(this, "Restock successful. New stock: " + newStock);
                    } else {
                        JOptionPane.showMessageDialog(this, "Unexpected error: Comic not found after update.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, message, "Restock Failed", JOptionPane.WARNING_MESSAGE);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
         new RestockComics();
    }
}
