import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AdminLogin extends JFrame implements ActionListener {
    JTextField usernameField;
    JPasswordField passwordField;
    JButton loginBtn, backBtn;

    public AdminLogin() {
        setTitle("Admin Login");
        setSize(400, 300);
        setLayout(null);
        getContentPane().setBackground(new Color(248, 249, 250));

        JLabel title = new JLabel("Admin Login");
        title.setBounds(140, 20, 200, 30);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        add(title);

        JLabel userLbl = new JLabel("Username:");
        userLbl.setBounds(60, 80, 100, 30);
        add(userLbl);

        usernameField = new JTextField();
        usernameField.setBounds(160, 80, 180, 30);
        add(usernameField);

        JLabel passLbl = new JLabel("Password:");
        passLbl.setBounds(60, 130, 100, 30);
        add(passLbl);

        passwordField = new JPasswordField();
        passwordField.setBounds(160, 130, 180, 30);
        add(passwordField);

        loginBtn = new JButton("Login");
        loginBtn.setBounds(80, 190, 100, 35);
        styleButton(loginBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(210, 190, 100, 35);
        styleButton(backBtn);

        add(loginBtn);
        add(backBtn);

        loginBtn.addActionListener(this);
        backBtn.addActionListener(this);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void styleButton(JButton btn) {
        btn.setBackground(new Color(0, 123, 255));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginBtn) {
            try {
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM admin WHERE username=? AND password=?"
                );
                ps.setString(1, usernameField.getText().trim());
                ps.setString(2, new String(passwordField.getPassword()).trim());

                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    dispose();
                    new AdminDashboard(); // Opens dashboard directly
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid username or password!");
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
