import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    public Dashboard() {
        setTitle("Faculty Dashboard");
        setSize(350, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 1, 10, 10));

        JButton addButton = new JButton("Add Faculty");
        JButton searchButton = new JButton("Search Faculty");
        JButton updateButton = new JButton("Update/Delete Faculty");
        JButton passwordButton = new JButton("Change Password");

        panel.add(addButton);
        panel.add(searchButton);
        panel.add(updateButton);
        panel.add(passwordButton);

        add(panel);

        addButton.addActionListener(e -> new AddFaculty().setVisible(true));
        searchButton.addActionListener(e -> new SearchFaculty().setVisible(true));
        updateButton.addActionListener(e -> new UpdateFaculty().setVisible(true));
        passwordButton.addActionListener(e -> new ChangePassword().setVisible(true));
    }
}
