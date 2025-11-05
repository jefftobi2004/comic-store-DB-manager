import com.mysql.cj.Session;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class OrderConfirmation extends JFrame {
    private JTextField addressField;
    private JComboBox<String> paymentMethodCombo;
    private JComboBox<String> shippingMethodCombo;
    private JLabel totalPriceLabel;
    private JButton confirmButton;

    public OrderConfirmation(double totalPrice) {
        setTitle("Confirm Your Order");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        formPanel.add(new JLabel("Shipping Address:"));
        addressField = new JTextField();
        formPanel.add(addressField);

        formPanel.add(new JLabel("Payment Method:"));
        paymentMethodCombo = new JComboBox<>(new String[] { "Credit Card", "Cash", "PayPal" });
        formPanel.add(paymentMethodCombo);

        formPanel.add(new JLabel("Shipping Method:"));
        shippingMethodCombo = new JComboBox<>(new String[] { "Standard", "Express" });
        formPanel.add(shippingMethodCombo);

        formPanel.add(new JLabel("Total Price:"));
        totalPriceLabel = new JLabel(String.format("%.2f RON", totalPrice));
        formPanel.add(totalPriceLabel);

        add(formPanel, BorderLayout.CENTER);

        confirmButton = new JButton("Confirm Order");
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(confirmButton);
        add(buttonPanel, BorderLayout.SOUTH);

        confirmButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                final String DB_URL = "jdbc:mysql://localhost:3306/comic_books";
                final String DB_user = "root";
                final String DB_password = "rebel2004";

                int clientID = UserSession.getClientId();
                String address = addressField.getText();
                String payment = (String) paymentMethodCombo.getSelectedItem();
                String shipping = (String) shippingMethodCombo.getSelectedItem();

                if (address.isEmpty()) {
                    JOptionPane.showMessageDialog(OrderConfirmation.this, "Please enter a shipping address.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                try {
                    Connection conn = DriverManager.getConnection(DB_URL, DB_user, DB_password);
                    String sql = "INSERT INTO orders (id_client, shipping_address, payment_method, shipping_method) " +
                                 "VALUES (?, ?, ?, ?)";
                    PreparedStatement preparedStatement = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

                    preparedStatement.setInt(1, clientID);
                    preparedStatement.setString(2, address);
                    preparedStatement.setString(3, payment);
                    preparedStatement.setString(4, shipping);

                    int affectedRows = preparedStatement.executeUpdate();

                    if (affectedRows > 0) {
                        ResultSet generatedKeys = preparedStatement.getGeneratedKeys();
                        if (generatedKeys.next()) {
                            int generatedOrderId = generatedKeys.getInt(1);
                            JOptionPane.showMessageDialog(OrderConfirmation.this, "Order submitted! Order ID: " + generatedOrderId);

                            ComicBookOrder.insertOrderItems(generatedOrderId);

                            callFinalizeOrderProcedure(generatedOrderId);

                            checkForPromotion(generatedOrderId);

                            dispose();

                        } else {
                            JOptionPane.showMessageDialog(OrderConfirmation.this, "Order submitted, but failed to retrieve order ID.", "Warning", JOptionPane.WARNING_MESSAGE);
                        }
                    } else {
                        JOptionPane.showMessageDialog(OrderConfirmation.this, "Failed to submit order.", "Error", JOptionPane.ERROR_MESSAGE);
                    }


                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });

        setVisible(true);
    }

    public void callFinalizeOrderProcedure(int orderID) {
        final String DB_URL = "jdbc:mysql://localhost:3306/comic_books";
        final String DB_user = "root";
        final String DB_password = "rebel2004";

        try {
            Connection conn = DriverManager.getConnection(DB_URL, DB_user, DB_password);
            CallableStatement callableStmt = conn.prepareCall("{CALL process_order(?)}");

            callableStmt.setInt(1, orderID);
            callableStmt.execute();

        } catch (SQLException e) {
            throw new RuntimeException("Error calling stored procedure process_order", e);
        }
    }

    public void checkForPromotion(int orderID) {
        final String DB_URL = "jdbc:mysql://localhost:3306/comic_books";
        final String DB_user = "root";
        final String DB_password = "rebel2004";

        try {
            Connection conn = DriverManager.getConnection(DB_URL, DB_user, DB_password);
            String sql = "SELECT final_price FROM orders WHERE id_order = ? AND discount = 'YES'";
            PreparedStatement preparedStatement = conn.prepareStatement(sql);

            preparedStatement.setInt(1, orderID);
            ResultSet resultSet = preparedStatement.executeQuery();

            if(resultSet.next()) {
                double finalPrice = resultSet.getDouble("final_price");
                JOptionPane.showMessageDialog(OrderConfirmation.this, "Felicitari ! Beneficiezi de o reducere de 15% la aceasta comanda. Pretul final este de: " + finalPrice + "lei !");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
