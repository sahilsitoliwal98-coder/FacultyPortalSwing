import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SearchFaculty extends JFrame {

    public SearchFaculty() {
        setTitle("Search Faculty");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 2, 10, 10));

        JLabel searchLabel = new JLabel("Enter Name to Search:");
        JTextField searchField = new JTextField();
        JButton searchButton = new JButton("Search");
        JTextArea resultArea = new JTextArea();
        resultArea.setEditable(false);

        panel.add(searchLabel);
        panel.add(searchField);
        panel.add(new JLabel());
        panel.add(searchButton);

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(resultArea), BorderLayout.CENTER);

        searchButton.addActionListener(e -> {
            String keyword = searchField.getText().trim();
            if (keyword.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Write Here !");
                return;
            }

            try (Connection conn = DBConnection.getConnection()) {
                String query = "SELECT * FROM meetings WHERE title LIKE ?";
                PreparedStatement pstmt = conn.prepareStatement(query);
                pstmt.setString(1, "%" + keyword + "%");
                ResultSet rs = pstmt.executeQuery();

                StringBuilder sb = new StringBuilder();
                boolean found = false;
                while (rs.next()) {
                    found = true;
                    sb.append("ID: ").append(rs.getString("meeting_id"))
                            .append("\nName: ").append(rs.getString("title"))
                            .append("\nDepartment: ").append(rs.getString("department"))
                            .append("\n--------------------\n");
                }

                if (found) {
                    resultArea.setText(sb.toString());
                } else {
                    resultArea.setText("Faculty Not Found !");
                }

            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });
    }
}