import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AddFaculty extends JFrame {

    public AddFaculty() {
        setTitle("Add Faculty");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2, 10, 10));

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();

        JLabel deptLabel = new JLabel("Department:");
        JTextField deptField = new JTextField();

        JButton saveButton = new JButton("Save");

        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(deptLabel);
        panel.add(deptField);
        panel.add(new JLabel()); // empty space
        panel.add(saveButton);

        add(panel);

        // Save button click hone par database me data save hoga
        saveButton.addActionListener(e -> {
            String name = nameField.getText().trim();
            String dept = deptField.getText().trim();

            if (name.isEmpty() || dept.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please sabhi fields bharein!");
                return;
            }

            // Database connection call karke data insert kar rahe hain
            try (Connection conn = DBConnection.getConnection()) {
                if (conn != null) {
                    // Tumhari meetings table ke columns ke mutabiq query
                    String query = "INSERT INTO meetings (meeting_id, title, department, meeting_date, meeting_time, venue) VALUES (?, ?, ?, ?, ?, ?)";

                    PreparedStatement pstmt = conn.prepareStatement(query);
                    pstmt.setString(1, "FAC-" + System.currentTimeMillis()); // Unique ID
                    pstmt.setString(2, name);   // Name ko title me daal rahe hain
                    pstmt.setString(3, dept);   // Department
                    pstmt.setString(4, "2026-06-08"); // Default date
                    pstmt.setString(5, "10:00 AM");   // Default time
                    pstmt.setString(6, "Main Block"); // Default venue

                    pstmt.executeUpdate();
                    JOptionPane.showMessageDialog(this, "Faculty Successfully Added!");
                    dispose(); // Window close ho jayegi
                } else {
                    JOptionPane.showMessageDialog(this, "Database Connection Fail ho gaya!");
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });
    }
}