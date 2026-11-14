import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateFaculty extends JFrame {

    public UpdateFaculty() {
        setTitle("Update/Delete Faculty");
        setSize(350, 220);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 2, 10, 10));

        JLabel idLabel = new JLabel("Faculty ID:");
        JTextField idField = new JTextField();

        JLabel nameLabel = new JLabel("New Name:");
        JTextField nameField = new JTextField();

        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");

        panel.add(idLabel);
        panel.add(idField);
        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(updateButton);
        panel.add(deleteButton);

        add(panel);

        // Update Button Action
        updateButton.addActionListener(e -> {
            String id = idField.getText().trim();
            String newName = nameField.getText().trim();

            if (id.isEmpty() || newName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "ID aur New Name Fill!");
                return;
            }

            try (Connection conn = DBConnection.getConnection()) {
                String query = "UPDATE meetings SET title = ? WHERE meeting_id = ?";
                PreparedStatement pstmt = conn.prepareStatement(query);
                pstmt.setString(1, newName);
                pstmt.setString(2, id);

                int rowsAffected = pstmt.executeUpdate();
                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(this, "Successfully Update !");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "This ID database Not Found!");
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        });

        // Delete Button Action
        deleteButton.addActionListener(e -> {
            String id = idField.getText().trim();

            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please Faculty ID Detail!");
                return;
            }

            try (Connection conn = DBConnection.getConnection()) {
                String query = "DELETE FROM meetings WHERE meeting_id = ?";
                PreparedStatement pstmt = conn.prepareStatement(query);
                pstmt.setString(1, id);

                int rowsAffected = pstmt.executeUpdate();
                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(this, "Successfully Delete !");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "This ID database Not Found!");
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        });
    }
}