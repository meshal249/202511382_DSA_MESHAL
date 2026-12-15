import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private final JTextField userField = new JTextField(15);
    private final JPasswordField passField = new JPasswordField(15);

    public LoginFrame() {
        setTitle("Login - Attendance System");
        setSize(360, 240);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 6, 6, 6);
        g.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Attendance System", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        g.gridx = 0; g.gridy = 0; g.gridwidth = 2;
        panel.add(title, g);

        g.gridwidth = 1;
        g.gridy = 1; g.gridx = 0; panel.add(new JLabel("Username:"), g);
        g.gridx = 1; panel.add(userField, g);

        g.gridy = 2; g.gridx = 0; panel.add(new JLabel("Password:"), g);
        g.gridx = 1; panel.add(passField, g);

        JButton loginBtn = new JButton("Login");
        g.gridy = 3; g.gridx = 0; g.gridwidth = 2;
        panel.add(loginBtn, g);

        loginBtn.addActionListener(e -> doLogin());
        passField.addActionListener(e -> doLogin()); // Enter key

        setContentPane(panel);
    }

    private void doLogin() {
        String u = userField.getText().trim();
        String p = new String(passField.getPassword());

        if (u.equals(AttendanceApp.USERNAME) && p.equals(AttendanceApp.PASSWORD)) {
            dispose();
            new AttendanceFrame().setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Wrong username or password!",
                    "Login Failed", JOptionPane.ERROR_MESSAGE);
            passField.setText("");
        }
    }
}
