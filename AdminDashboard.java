import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AdminDashboard extends JFrame implements ActionListener {
    JTable table;
    DefaultTableModel model;
    JComboBox<String> statusBox;
    JTextField idField;
    JButton updateBtn, refreshBtn, backBtn;

    public AdminDashboard() {
        setTitle("Admin Dashboard - Customer Query Management");
        setSize(800, 500);
        setLayout(null);
        getContentPane().setBackground(new Color(248, 249, 250));

        JLabel title = new JLabel("Admin Dashboard");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setBounds(300, 20, 300, 30);
        add(title);

        // Table setup
        String[] columns = {"Query ID", "Customer Name", "Email", "Message", "Status"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(50, 80, 700, 250);
        add(sp);

        // Input for Query ID
        JLabel idLabel = new JLabel("Enter Query ID:");
        idLabel.setBounds(100, 350, 120, 30);
        add(idLabel);

        idField = new JTextField();
        idField.setBounds(220, 350, 100, 30);
        add(idField);

        // Dropdown for status
        JLabel statusLabel = new JLabel("Set Status:");
        statusLabel.setBounds(350, 350, 100, 30);
        add(statusLabel);

        String[] statuses = {"On Progress", "Resolved"};
        statusBox = new JComboBox<>(statuses);
        statusBox.setBounds(440, 350, 150, 30);
        add(statusBox);

        // Buttons
        updateBtn = new JButton("Update Status");
        updateBtn.setBounds(620, 350, 140, 30);
        styleButton(updateBtn);

        refreshBtn = new JButton("Refresh");
        refreshBtn.setBounds(620, 390, 140, 30);
        styleButton(refreshBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(50, 390, 100, 30);
        styleButton(backBtn);

        add(updateBtn);
        add(refreshBtn);
        add(backBtn);

        updateBtn.addActionListener(this);
        refreshBtn.addActionListener(this);
        backBtn.addActionListener(this);

        loadQueries();

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void styleButton(JButton btn) {
        btn.setBackground(new Color(0, 123, 255));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setFocusPainted(false);
    }

    // Load all queries into table
    private void loadQueries() {
        model.setRowCount(0);
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM queries");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String id = rs.getString("id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                String message = rs.getString("message");
                String status = rs.getString("status");

                if (status == null || status.isEmpty()) {
                    status = "";
                }

                model.addRow(new Object[]{id, name, email, message, status});
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage());
        }
    }

    // Update query status
    private void updateStatus() {
        String id = idField.getText().trim();
        String newStatus = statusBox.getSelectedItem().toString();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Query ID!");
            return;
        }

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("UPDATE queries SET status=? WHERE id=?");
            ps.setString(1, newStatus);
            ps.setString(2, id);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "✅ Query status updated!");
                loadQueries(); // refresh table
            } else {
                JOptionPane.showMessageDialog(this, "❌ Invalid Query ID!");
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error updating status: " + e.getMessage());
        }
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == updateBtn) {
            updateStatus();
        } else if (e.getSource() == refreshBtn) {
            loadQueries();
        } else if (e.getSource() == backBtn) {
            dispose();
            new AdminLogin();
        }
    }

    public static void main(String[] args) {
        new AdminDashboard();
    }
}
