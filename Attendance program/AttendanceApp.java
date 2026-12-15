import javax.swing.SwingUtilities;

public class AttendanceApp {

    // ====== Settings ======
    public static final String USERNAME = "admin";
    public static final String PASSWORD = "1234";
    public static final String FILE_NAME = "attendance.txt";

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
