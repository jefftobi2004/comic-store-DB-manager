import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AdminInterface extends JFrame {

    public AdminInterface() {
        setTitle("Comic Book Store - Admin Interface");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setResizable(false);

        Color primaryGreen = new Color(27, 153, 139);
        Font titleFont = new Font("SansSerif", Font.BOLD, 26);
        Font buttonFont = new Font("SansSerif", Font.BOLD, 16);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);

        JLabel titleLabel = new JLabel("Admin Panel", JLabel.CENTER);
        titleLabel.setFont(titleFont);
        titleLabel.setForeground(primaryGreen);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(30, 0, 30, 0));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(2, 1, 20, 20));
        centerPanel.setBackground(Color.WHITE);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(100, 300, 100, 300));

        JButton crudButton = new JButton("Comics CRUD");
        JButton restockButton = new JButton("Restock Comics");

        JButton[] adminButtons = {crudButton, restockButton};
        for (JButton button : adminButtons) {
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

        JButton backToMenuButton = new JButton("Back To Menu");
        backToMenuButton.setFont(new Font("SansSerif", Font.PLAIN, 12));
        backToMenuButton.setForeground(primaryGreen);
        backToMenuButton.setBackground(Color.WHITE);
        backToMenuButton.setFocusPainted(false);
        backToMenuButton.setBorder(BorderFactory.createLineBorder(primaryGreen));

        bottomPanel.add(backToMenuButton, BorderLayout.EAST);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);

        backToMenuButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new ComicBookMenu();
            }
        });

        crudButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new ComicsCRUD();
            }
        });

        restockButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new RestockComics();
            }
        });
    }


    public static void main(String[] args) {
        new AdminInterface();
    }
}
