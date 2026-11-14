import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ChangePassword extends JFrame {

    public ChangePassword() {
        setTitle("Change Password");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2, 10, 10));

        JLabel userLabel = new JLabel("Username/ID:");
        JTextField userField = new JTextField();

        JLabel newLabel = new JLabel("New Password:");
        JPasswordField newField = new JPasswordField();

        JButton updateButton = new JButton("Update Password");

        panel.add(userLabel);
        panel.add(userField);
        panel.add(newLabel);
        panel.add(newField);
        panel.add(new JLabel());
        panel.add(updateButton);

        add(panel);

        updateButton.addActionListener(e -> {
            String user = userField.getText().trim();
            String newPass = new String(newField.getPassword()).trim();

            if (user.isEmpty() || newPass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Sabhi fields bharein!");
                return;
            }

            // Database me password update karne ka code (Agar aapne users/admin table banayi hai)
            try (Connection conn = DBConnection.getConnection()) {
                // Note: Agar aapne alag se 'users' table banayi hai toh yahan table ka naam 'users' kar sakte hain
                String query = "UPDATE meetings SET department = ? WHERE meeting_id = ?"; // Example ke taur par
                PreparedStatement pstmt = conn.prepareStatement(query);
                pstmt.setString(1, newPass);
                pstmt.setString(2, user);

                int rows = pstmt.executeUpdate();
                if (rows > 0) {
                    JOptionPane.showMessageDialog(this, "Password Successfully Update Ho Gaya!");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "User ID nahi mili!");
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });
    }
}