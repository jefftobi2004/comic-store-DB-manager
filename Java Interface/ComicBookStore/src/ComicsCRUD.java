import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.ArrayList;

public class ComicsCRUD extends JFrame {

    private JTable comicTable;
    private DefaultTableModel tableModel;
    private static DefaultListModel<String> cartModel;

    public ComicsCRUD() {
        setTitle("Comic Book Order");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 700);
        setLocationRelativeTo(null);

        Color primaryGreen = new Color(34, 139, 34);
        Font buttonFont = new Font("Arial", Font.BOLD, 14);

        JPanel mainPanel = new JPanel(new BorderLayout());
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BorderLayout());
        leftPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        leftPanel.setPreferredSize(new Dimension(400, 0));

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBorder(BorderFactory.createTitledBorder("Comic Details"));


        JComboBox<String> authorDropdown = new JComboBox<>(getAuthorNames());
        authorDropdown.setMaximumSize(new Dimension(Integer.MAX_VALUE, 25));
        formPanel.add(new JLabel("Author:"));
        formPanel.add(authorDropdown);
        formPanel.add(Box.createVerticalStrut(10));


        JComboBox<String> franchiseDropdown = new JComboBox<>(getFranchiseNames());
        franchiseDropdown.setMaximumSize(new Dimension(Integer.MAX_VALUE, 25));
        formPanel.add(new JLabel("Franchise:"));
        formPanel.add(franchiseDropdown);
        formPanel.add(Box.createVerticalStrut(10));


        JTextField nameField = new JTextField();
        nameField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 25));
        formPanel.add(new JLabel("Name:"));
        formPanel.add(nameField);
        formPanel.add(Box.createVerticalStrut(10));


        JTextField ratingField = new JTextField();
        ratingField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 25));
        formPanel.add(new JLabel("Rating:"));
        formPanel.add(ratingField);
        formPanel.add(Box.createVerticalStrut(10));


        JTextField priceField = new JTextField();
        priceField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 25));
        formPanel.add(new JLabel("Price:"));
        formPanel.add(priceField);
        formPanel.add(Box.createVerticalStrut(10));


        JTextField stockField = new JTextField();
        stockField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 25));
        formPanel.add(new JLabel("Stock:"));
        formPanel.add(stockField);
        formPanel.add(Box.createVerticalStrut(10));


        JTextArea descArea = new JTextArea(4, 20);
        descArea.setLineWrap(true);
        descArea.setWrapStyleWord(true);
        JScrollPane descScroll = new JScrollPane(descArea);
        descScroll.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));
        formPanel.add(new JLabel("Description:"));
        formPanel.add(descScroll);
        formPanel.add(Box.createVerticalStrut(15));


        JPanel buttonsPanel = new JPanel(new GridLayout(2, 2, 10, 10));

        JButton createButton = new JButton("CREATE");
        JButton updateButton = new JButton("UPDATE");
        JButton deleteButton = new JButton("DELETE");
        JButton searchButton = new JButton("SEARCH");

        JButton[] buttons = {createButton, updateButton, deleteButton, searchButton};
        for (JButton btn : buttons) {
            btn.setFont(buttonFont);
            btn.setBackground(primaryGreen);
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            buttonsPanel.add(btn);
        }

        formPanel.add(buttonsPanel);

        leftPanel.add(formPanel, BorderLayout.CENTER);

        String[] columnNames = {"ID", "Name", "Author", "Franchise", "Price", "Stock", "Points"};
        tableModel = new DefaultTableModel(columnNames, 0);
        comicTable = new JTable(tableModel);
        JScrollPane tableScroll = new JScrollPane(comicTable);

        JButton backToAdminMenuButton = new JButton("Back to Admin Menu");
        backToAdminMenuButton.setFont(buttonFont);
        backToAdminMenuButton.setBackground(primaryGreen);
        backToAdminMenuButton.setForeground(Color.WHITE);
        backToAdminMenuButton.setFocusPainted(false);

        JButton refreshButton = new JButton("Refresh");
        refreshButton.setFont(buttonFont);
        refreshButton.setBackground(primaryGreen);
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setFocusPainted(false);

        rightPanel.add(tableScroll, BorderLayout.CENTER);
        JPanel rightBottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        rightBottomPanel.add(backToAdminMenuButton);
        rightBottomPanel.add(refreshButton);
        rightPanel.add(rightBottomPanel, BorderLayout.SOUTH);

        mainPanel.add(leftPanel, BorderLayout.WEST);
        mainPanel.add(rightPanel, BorderLayout.CENTER);

        add(mainPanel);
        setVisible(true);

        backToAdminMenuButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new AdminInterface();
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
                String author = (String) authorDropdown.getSelectedItem();
                String franchise = (String) franchiseDropdown.getSelectedItem();
                String name = nameField.getText().trim();
                loadFilteredComics("All", "All", " ");
            }
        });

        createButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String author = (String) authorDropdown.getSelectedItem();
                String franchise = (String) franchiseDropdown.getSelectedItem();
                String name = nameField.getText();
                Double rating = Double.parseDouble(ratingField.getText());
                Double price = Double.parseDouble(priceField.getText());
                int stock = Integer.parseInt(stockField.getText());
                String description = descArea.getText();
                createEntry(author, franchise, name, rating, price, stock, description);
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int[] selectedRows = comicTable.getSelectedRows();

                if (selectedRows.length == 0) {
                    JOptionPane.showMessageDialog(ComicsCRUD.this, "Please select at least one row to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int confirm = JOptionPane.showConfirmDialog(ComicsCRUD.this, "Are you sure you want to delete the selected entries?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
                if (confirm != JOptionPane.YES_OPTION) {
                    return;
                }

                for (int row : selectedRows) {
                    int comicId = (int) tableModel.getValueAt(row, 0);
                    deleteEntry(comicId);
                }

                loadFilteredComics("All", "All", " ");
            }
        });

        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String author = (String) authorDropdown.getSelectedItem();
                String franchise = (String) franchiseDropdown.getSelectedItem();
                String name = nameField.getText();
                String rating = ratingField.getText();
                String price = priceField.getText();
                String stock = stockField.getText();
                String description = descArea.getText();

                int[] selectedRows = comicTable.getSelectedRows();

                if (selectedRows.length != 1) {
                    JOptionPane.showMessageDialog(ComicsCRUD.this, "Please select just one row for update.", "No Selection", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int confirm = JOptionPane.showConfirmDialog(ComicsCRUD.this, "Are you sure you want to update the selected entry?", "Confirm Update", JOptionPane.YES_NO_OPTION);
                if (confirm != JOptionPane.YES_OPTION) {
                    return;
                }

                for (int row : selectedRows) {
                    int comicId = (int) tableModel.getValueAt(row, 0);
                    updateEntry(comicId, name, rating, price, stock, description, author, franchise);
                }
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

    private void deleteEntry(int comicId) {
        final String DB_URL = "jdbc:mysql://localhost:3306/comic_books";
        final String DB_user = "root";
        final String DB_password = "rebel2004";

        String sql = "DELETE FROM comics WHERE id_comic = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_user, DB_password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, comicId);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error deleting comic ID " + comicId + ": " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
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

    private int getAuthorIdByName(String authorName) {
        final String DB_URL = "jdbc:mysql://localhost:3306/comic_books";
        final String DB_user = "root";
        final String DB_password = "rebel2004";

        int authorId = -1;
        String sql = "SELECT id_author FROM author WHERE author_name = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_user, DB_password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, authorName);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                authorId = rs.getInt("id_author");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return authorId;
    }

    private int getFranchiseIdByName(String franchiseName) {
        final String DB_URL = "jdbc:mysql://localhost:3306/comic_books";
        final String DB_user = "root";
        final String DB_password = "rebel2004";

        int franchiseId = -1;
        String sql = "SELECT id_franchises FROM franchises WHERE franchises_name = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_user, DB_password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, franchiseName);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                franchiseId = rs.getInt("id_franchises");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return franchiseId;
    }

    private void createEntry(String authorName, String franchiseName, String name, double rating, double price, int stock, String description) {
        final String DB_URL = "jdbc:mysql://localhost:3306/comic_books";
        final String DB_user = "root";
        final String DB_password = "rebel2004";

        int authorId = getAuthorIdByName(authorName);
        int franchiseId = getFranchiseIdByName(franchiseName);

        if (authorId == -1 || franchiseId == -1) {
            JOptionPane.showMessageDialog(this, "Invalid author or franchise selected.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String sql = "INSERT INTO comics (id_author, id_franchises, comic_name, rating, price, stock, short_description) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_user, DB_password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, authorId);
            pstmt.setInt(2, franchiseId);
            pstmt.setString(3, name);
            pstmt.setDouble(4, rating);
            pstmt.setDouble(5, price);
            pstmt.setInt(6, stock);
            pstmt.setString(7, description);

            int rowsInserted = pstmt.executeUpdate();

            if (rowsInserted > 0) {
                JOptionPane.showMessageDialog(this, "Comic added successfully!");
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error inserting comic: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateEntry(int comicId, String name, String ratingStr, String priceStr, String stockStr,
                             String description, String authorName, String franchiseName) {
        final String DB_URL = "jdbc:mysql://localhost:3306/comic_books";
        final String DB_user = "root";
        final String DB_password = "rebel2004";

        StringBuilder sql = new StringBuilder("UPDATE comics SET ");
        ArrayList<Object> params = new ArrayList<>();

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_user, DB_password)) {

            if (name != null && !name.isBlank()) {
                sql.append("comic_name = ?, ");
                params.add(name);
            }

            if (ratingStr != null && !ratingStr.isBlank()) {
                double rating = Double.parseDouble(ratingStr);
                sql.append("rating = ?, ");
                params.add(rating);
            }

            if (priceStr != null && !priceStr.isBlank()) {
                double price = Double.parseDouble(priceStr);
                sql.append("price = ?, ");
                params.add(price);
            }

            if (stockStr != null && !stockStr.isBlank()) {
                int stock = Integer.parseInt(stockStr);
                sql.append("stock = ?, ");
                params.add(stock);
            }

            if (description != null && !description.isBlank()) {
                sql.append("description = ?, ");
                params.add(description);
            }

            if (authorName != null && !authorName.isBlank()) {
                int authorId = getAuthorIdByName(authorName);
                sql.append("id_author = ?, ");
                params.add(authorId);
            }

            if (franchiseName != null && !franchiseName.isBlank()) {
                int franchiseId = getFranchiseIdByName(franchiseName);
                sql.append("id_franchises = ?, ");
                params.add(franchiseId);
            }

            if (params.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No fields to update.", "Nothing to do", JOptionPane.WARNING_MESSAGE);
                return;
            }

            sql.setLength(sql.length() - 2);
            sql.append(" WHERE id_comic = ?");
            params.add(comicId);

            PreparedStatement pstmt = conn.prepareStatement(sql.toString());

            for (int i = 0; i < params.size(); i++) {
                pstmt.setObject(i + 1, params.get(i));
            }

            int affected = pstmt.executeUpdate();
            if (affected > 0) {
                JOptionPane.showMessageDialog(this, "Comic updated successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Comic update failed.", "Failure", JOptionPane.ERROR_MESSAGE);
            }

            loadFilteredComics("All", "All", "");

        } catch (SQLException | NumberFormatException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error during update: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    public static void main(String[] args) {
        new ComicsCRUD();
    }
}
