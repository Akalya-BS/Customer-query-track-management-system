import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class Main {
    public static void main(String[] args) {
        new WelcomePage();
    }
}

class WelcomePage extends JFrame implements ActionListener {
    JButton adminLoginBtn, customerQueryBtn, exitBtn;

    public WelcomePage() {
        setTitle("Customer Query Management System");
        setSize(500, 400);
        setLayout(null);
        getContentPane().setBackground(new Color(240, 248, 255));

        JLabel title = new JLabel("Customer Query Management System");
        title.setBounds(50, 40, 400, 30);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        add(title);

        adminLoginBtn = new JButton("Admin Login");
        adminLoginBtn.setBounds(150, 120, 200, 40);
        styleButton(adminLoginBtn);

        customerQueryBtn = new JButton("Customer Query Form");
        customerQueryBtn.setBounds(150, 180, 200, 40);
        styleButton(customerQueryBtn);

        exitBtn = new JButton("Exit");
        exitBtn.setBounds(150, 240, 200, 40);
        styleButton(exitBtn);

        add(adminLoginBtn);
        add(customerQueryBtn);
        add(exitBtn);

        adminLoginBtn.addActionListener(this);
        customerQueryBtn.addActionListener(this);
        exitBtn.addActionListener(this);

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
        if (e.getSource() == adminLoginBtn) {
            dispose();
            new AdminLogin();
        } else if (e.getSource() == customerQueryBtn) {
            dispose();
            new CustomerForm();
        } else if (e.getSource() == exitBtn) {
            System.exit(0);
        }
    }
}
