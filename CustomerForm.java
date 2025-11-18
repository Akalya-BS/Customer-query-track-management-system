import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class CustomerForm extends JFrame implements ActionListener {
    JTextField nameField, emailField;
    JTextArea queryArea;
    JButton submitBtn, backBtn;

    public CustomerForm() {
        setTitle("Customer Query Form");
        setSize(500, 450);
        setLayout(null);
        getContentPane().setBackground(new Color(248, 249, 250));

        JLabel title = new JLabel("Submit Your Query");
        title.setBounds(150, 20, 300, 30);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        add(title);

        JLabel nameLbl = new JLabel("Name:");
        nameLbl.setBounds(80, 80, 100, 30);
        add(nameLbl);

        nameField = new JTextField();
        nameField.setBounds(180, 80, 220, 30);
        add(nameField);

        JLabel emailLbl = new JLabel("Email:");
        emailLbl.setBounds(80, 130, 100, 30);
        add(emailLbl);

        emailField = new JTextField();
        emailField.setBounds(180, 130, 220, 30);
        add(emailField);

        JLabel queryLbl = new JLabel("Query:");
        queryLbl.setBounds(80, 180, 100, 30);
        add(queryLbl);

        queryArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(queryArea);
        scrollPane.setBounds(180, 180, 220, 100);
        add(scrollPane);

        submitBtn = new JButton("Submit");
        submitBtn.setBounds(120, 320, 100, 40);
        styleButton(submitBtn);
        add(submitBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(260, 320, 100, 40);
        styleButton(backBtn);
        add(backBtn);

        submitBtn.addActionListener(this);
        backBtn.addActionListener(this);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void styleButton(JButton btn) {
        btn.setBackground(new Color(40, 167, 69));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submitBtn) {
            try {
                Connection con = DBConnection.getConnection();
                if (con == null) {
                    JOptionPane.showMessageDialog(this, "Database not connected!");
                    return;
                }

                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO customer_queries (name, email, query) VALUES (?, ?, ?)"
                );
                ps.setString(1, nameField.getText().trim());
                ps.setString(2, emailField.getText().trim());
                ps.setString(3, queryArea.getText().trim());

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    JOptionPane.showMessageDialog(this, "✅ Query Submitted Successfully!");
                    dispose();
                    new WelcomePage();
                } else {
                    JOptionPane.showMessageDialog(this, "❌ Failed to Submit Query!");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        } else if (e.getSource() == backBtn) {
            dispose();
            new WelcomePage();
        }
    }
}
