import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.ArrayList;

public class ComicBookOrder extends JFrame {
    private JTable comicTable;
    private DefaultTableModel tableModel;
    private static DefaultListModel<String> cartModel;

    public ComicBookOrder() {
        setTitle("Comic Book Order");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 700);
        setLocationRelativeTo(null);

        Color primaryGreen = new Color(34, 139, 34);
        Font buttonFont = new Font("Arial", Font.BOLD, 14);

        // Impartim panel-ul in doua sectiuni (stanga si dreapta)
        JPanel mainPanel = new JPanel(new BorderLayout());
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BorderLayout());
        leftPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Partea de sus a Panel-ului stang (Pentru filtrarea de rezultate)
        JPanel filterPanel = new JPanel();
        filterPanel.setLayout(new BoxLayout(filterPanel, BoxLayout.Y_AXIS));
        filterPanel.setBorder(BorderFactory.createTitledBorder("Filter Comic Book"));

        JComboBox<String> authorDropdown = new JComboBox<>(getAuthorNames());
        JComboBox<String> franchiseDropdown = new JComboBox<>(getFranchiseNames());
        JTextField nameField = new JTextField();
        nameField.setPreferredSize(new Dimension(200, 25));

        JButton searchButton = new JButton("Search");
        searchButton.setFont(buttonFont);
        searchButton.setBackground(primaryGreen);
        searchButton.setForeground(Color.WHITE);
        searchButton.setFocusPainted(false);

        JButton refreshButton = new JButton("Refresh");
        refreshButton.setFont(buttonFont);
        refreshButton.setBackground(Color.GRAY);
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setFocusPainted(false);

        filterPanel.add(new JLabel("Author: "));
        filterPanel.add(authorDropdown);
        filterPanel.add(Box.createVerticalStrut(10));
        filterPanel.add(new JLabel("Franchise:"));
        filterPanel.add(franchiseDropdown);
        filterPanel.add(Box.createVerticalStrut(10));
        filterPanel.add(new JLabel("Name:"));
        filterPanel.add(nameField);
        filterPanel.add(Box.createVerticalStrut(10));
        filterPanel.add(searchButton);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 0));
        buttonPanel.add(searchButton);
        buttonPanel.add(refreshButton);
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        filterPanel.add(buttonPanel);

        // Partea de jos a Panel-ului stang (Shopping Cart)
        JPanel cartPanel = new JPanel(new BorderLayout());
        cartPanel.setBorder(BorderFactory.createTitledBorder("Shopping Cart"));
        cartModel = new DefaultListModel<>();
        JList<String> cartList = new JList<>(cartModel);
        JScrollPane cartScroll = new JScrollPane(cartList);
        cartPanel.add(cartScroll, BorderLayout.CENTER);

        JButton placeOrderButton = new JButton("Place Order");
        placeOrderButton.setFont(buttonFont);
        placeOrderButton.setBackground(primaryGreen);
        placeOrderButton.setForeground(Color.WHITE);
        placeOrderButton.setFocusPainted(false);
        cartPanel.add(placeOrderButton, BorderLayout.SOUTH);

        // Combinam partea de sus si de jos
        JPanel leftSplitPanel = new JPanel();
        leftSplitPanel.setLayout(new BoxLayout(leftSplitPanel, BoxLayout.Y_AXIS));
        leftSplitPanel.add(filterPanel);
        leftSplitPanel.add(Box.createVerticalStrut(20));
        leftSplitPanel.add(cartPanel);
        leftPanel.add(leftSplitPanel, BorderLayout.CENTER);

        // Panel-ul drept cu lista de comic-uri
        String[] columnNames = {"ID", "Name", "Author", "Franchise", "Price", "Stock", "Points"};
        tableModel = new DefaultTableModel(columnNames, 0);
        comicTable = new JTable(tableModel);
        JScrollPane tableScroll = new JScrollPane(comicTable);

        JButton backToMenuButton = new JButton("Back to Menu");
        backToMenuButton.setFont(buttonFont);
        backToMenuButton.setBackground(primaryGreen);
        backToMenuButton.setForeground(Color.WHITE);
        backToMenuButton.setFocusPainted(false);

        JButton addToCartButton = new JButton("Add to Cart");
        addToCartButton.setFont(buttonFont);
        addToCartButton.setBackground(primaryGreen);
        addToCartButton.setForeground(Color.WHITE);
        addToCartButton.setFocusPainted(false);

        rightPanel.add(tableScroll, BorderLayout.CENTER);
        JPanel rightBottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        rightBottomPanel.add(backToMenuButton);
        rightBottomPanel.add(addToCartButton);
        rightPanel.add(rightBottomPanel, BorderLayout.SOUTH);

        mainPanel.add(leftPanel, BorderLayout.WEST);
        mainPanel.add(rightPanel, BorderLayout.CENTER);

        add(mainPanel);
        setVisible(true);

        backToMenuButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new ComicBookMenu();
            }
        });

        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String author = (String) authorDropdown.getSelectedItem();
                String franchise = (String) franchiseDropdown.getSelectedItem();
                String name = nameField.getText().trim();
                loadFilteredComics(author, franchise, name);
            }
        });

        refreshButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                authorDropdown.setSelectedItem("All");
                franchiseDropdown.setSelectedItem("All");
                nameField.setText("");
                loadFilteredComics("All", "All", "");
            }
        });

        addToCartButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int[] selectedRows = comicTable.getSelectedRows();
                for (int row : selectedRows) {
                    String comicName = tableModel.getValueAt(row, 1).toString();
                    int availableStock = (int) tableModel.getValueAt(row, 5); // coloana 5 = stock

                    if (!cartModel.contains(comicName)) {
                        String quantityStr = JOptionPane.showInputDialog(
                                ComicBookOrder.this,
                                "Enter quantity for " + comicName + " (Available: " + availableStock + "):",
                                "Quantity",
                                JOptionPane.PLAIN_MESSAGE
                        );

                        if (quantityStr != null && !quantityStr.isEmpty()) {
                            try {
                                int qty = Integer.parseInt(quantityStr);
                                if (qty <= 0) {
                                    JOptionPane.showMessageDialog(
                                            ComicBookOrder.this,
                                            "Quantity must be at least 1.",
                                            "Error",
                                            JOptionPane.ERROR_MESSAGE
                                    );
                                } else if (qty > availableStock) {
                                    JOptionPane.showMessageDialog(
                                            ComicBookOrder.this,
                                            "Only " + availableStock + " units available.",
                                            "Not Enough Stock",
                                            JOptionPane.WARNING_MESSAGE
                                    );
                                } else {
                                    cartModel.addElement(comicName + " (Qty: " + qty + ")");
                                }
                            } catch (NumberFormatException ex) {
                                JOptionPane.showMessageDialog(
                                        ComicBookOrder.this,
                                        "Invalid quantity entered.",
                                        "Error",
                                        JOptionPane.ERROR_MESSAGE
                                );
                            }
                        }
                    }
                }
            }
        });

        cartList.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyPressed(java.awt.event.KeyEvent e) {
                if (e.getKeyCode() == java.awt.event.KeyEvent.VK_DELETE) {
                    int[] selectedIndices = cartList.getSelectedIndices();
                    // remove from end to avoid shifting issues
                    for (int i = selectedIndices.length - 1; i >= 0; i--) {
                        cartModel.removeElementAt(selectedIndices[i]);
                    }
                }
            }
        });

        placeOrderButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new OrderConfirmation(calculateTotalPrice());
            }
        });

    }

    private String[] getAuthorNames() {
        final String DB_URL = "jdbc:mysql://localhost:3306/comic_books";
        final String DB_user = "root";
        final String DB_password = "rebel2004";

        ArrayList<String> authorsList = new ArrayList<>();
        authorsList.add("All");
        try {
            Connection conn = DriverManager.getConnection(DB_URL, DB_user, DB_password);
            String sql = "SELECT DISTINCT author_name FROM author";
            Statement stmt = conn.createStatement();
            ResultSet resultSet = stmt.executeQuery(sql);
            while(resultSet.next()) {
                authorsList.add(resultSet.getString("author_name"));
            }

            resultSet.close();
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return authorsList.toArray(new String[0]);
    }

    private String[] getFranchiseNames() {
        final String DB_URL = "jdbc:mysql://localhost:3306/comic_books";
        final String DB_user = "root";
        final String DB_password = "rebel2004";

        ArrayList<String> franchisesList = new ArrayList<>();
        franchisesList.add("All");
        try {
            Connection conn = DriverManager.getConnection(DB_URL, DB_user, DB_password);
            String sql = "SELECT DISTINCT franchises_name FROM franchises";
            Statement stmt = conn.createStatement();
            ResultSet resultSet = stmt.executeQuery(sql);
            while(resultSet.next()) {
                franchisesList.add(resultSet.getString("franchises_name"));
            }

            resultSet.close();
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return franchisesList.toArray(new String[0]);
    }

    public void loadFilteredComics(String author, String franchise, String name) {

        final String DB_URL = "jdbc:mysql://localhost:3306/comic_books";
        final String DB_user = "root";
        final String DB_password = "rebel2004";

        tableModel.setRowCount(0);

        String baseQuery = "SELECT c.id_comic, a.author_name, f.franchises_name, c.comic_name, c.rating, c.price, c.stock, c.points " +
                           "FROM comics c " +
                           "JOIN author a ON c.id_author = a.id_author " +
                           "JOIN franchises f ON c.id_franchises = f.id_franchises";

        ArrayList<String> whereClauses = new ArrayList<>();

        if (!"All".equals(author)) {
            whereClauses.add("a.author_name = '" + author.replace("'", "''") + "'");
        }
        if (!"All".equals(franchise)) {
            whereClauses.add("f.franchises_name = '" + franchise.replace("'", "''") + "'");
        }
        if (!name.isEmpty()) {
            whereClauses.add("c.comic_name LIKE '%" + name.replace("'", "''") + "%'");
        }

        String fullQuery = baseQuery;
        if (!whereClauses.isEmpty()) {
            fullQuery += " WHERE " + String.join(" AND ", whereClauses);
        }
        fullQuery += " ORDER BY c.id_comic";

        try {
            Connection conn = DriverManager.getConnection(DB_URL, DB_user, DB_password);
            Statement stmt = conn.createStatement();
            ResultSet resultSet = stmt.executeQuery(fullQuery);

            while(resultSet.next()) {
                tableModel.addRow(new Object[]{
                        resultSet.getInt("id_comic"),
                        resultSet.getString("comic_name"),
                        resultSet.getString("author_name"),
                        resultSet.getString("franchises_name"),
                        resultSet.getDouble("price"),
                        resultSet.getInt("stock"),
                        resultSet.getInt("points")
                });
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public double calculateTotalPrice() {
        final String DB_URL = "jdbc:mysql://localhost:3306/comic_books";
        final String DB_user = "root";
        final String DB_password = "rebel2004";

        double total = 0.0;

        try {
            Connection conn = DriverManager.getConnection(DB_URL, DB_user, DB_password);

            for (int i = 0; i < cartModel.size(); i++) {
                String itemStr = cartModel.getElementAt(i); // ex: "Batman (Qty: 3)"
                String namePart = itemStr.substring(0, itemStr.indexOf(" (Qty:")).trim();
                String qtyStr = itemStr.substring(itemStr.indexOf("Qty: ") + 5, itemStr.indexOf(")")).trim();
                int quantity = Integer.parseInt(qtyStr);

                String idQuery = "SELECT id_comic FROM comics WHERE comic_name = ?";
                PreparedStatement idStmt = conn.prepareStatement(idQuery);
                idStmt.setString(1, namePart);
                ResultSet rs = idStmt.executeQuery();

                if (rs.next()) {
                    int comicId = rs.getInt("id_comic");

                    String sql = "{? = call calculate_total_price_per_product(?, ?)}";
                    CallableStatement stmt = conn.prepareCall(sql);
                    stmt.registerOutParameter(1, java.sql.Types.DECIMAL);
                    stmt.setInt(2, comicId);
                    stmt.setInt(3, quantity);

                    stmt.execute();
                    total += stmt.getDouble(1);
                    stmt.close();
                }

                rs.close();
                idStmt.close();
            }

            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return total;
    }

    public static void insertOrderItems(int orderID) {
        final String DB_URL = "jdbc:mysql://localhost:3306/comic_books";
        final String DB_user = "root";
        final String DB_password = "rebel2004";

        try {
            Connection conn = DriverManager.getConnection(DB_URL, DB_user, DB_password);

            for (int i = 0; i < cartModel.size(); i++) {
                String itemStr = cartModel.getElementAt(i); // ex: "Batman (Qty: 3)"
                String namePart = itemStr.substring(0, itemStr.indexOf(" (Qty:")).trim();
                String qtyStr = itemStr.substring(itemStr.indexOf("Qty: ") + 5, itemStr.indexOf(")")).trim();
                int quantityInt = Integer.parseInt(qtyStr);

                String idQuery = "SELECT id_comic FROM comics WHERE comic_name = ?";
                PreparedStatement idStmt = conn.prepareStatement(idQuery);
                idStmt.setString(1, namePart);
                ResultSet rs = idStmt.executeQuery();

                if(rs.next()) {
                    int comicId = rs.getInt("id_comic");

                    String sql = "INSERT INTO order_items (id_order, id_comic, quantity) VALUES (?, ?, ?)";
                    PreparedStatement stmt = conn.prepareStatement(sql);
                    stmt.setInt(1, orderID);
                    stmt.setInt(2, comicId);
                    stmt.setInt(3, quantityInt);

                    stmt.executeUpdate();
                } else {
                    System.out.println("Comic not found in DB: " + namePart);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public static void main(String[] args) {
        new ComicBookOrder();
    }
}



















