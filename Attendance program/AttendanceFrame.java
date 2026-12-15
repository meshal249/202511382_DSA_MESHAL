import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AttendanceFrame extends JFrame {

    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private final JTextField nameField = new JTextField(15);
    private final JTextField rollField = new JTextField(15);
    private final JComboBox<String> statusBox =
            new JComboBox<>(new String[]{"Present", "Absent", "Late"});
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"Name", "Roll No", "Status", "Date", "Time"}, 0) {
        @Override
        public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);

    public AttendanceFrame() {
        setTitle("Attendance System");
        setSize(680, 480);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // ---- Form (top) ----
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Mark Attendance"));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 8, 5, 8);
        g.fill = GridBagConstraints.HORIZONTAL;

        g.gridx = 0; g.gridy = 0; form.add(new JLabel("Student Name:"), g);
        g.gridx = 1; form.add(nameField, g);
        g.gridx = 2; form.add(new JLabel("Roll No:"), g);
        g.gridx = 3; form.add(rollField, g);

        g.gridx = 0; g.gridy = 1; form.add(new JLabel("Status:"), g);
        g.gridx = 1; form.add(statusBox, g);

        JButton markBtn = new JButton("Mark Attendance");
        g.gridx = 2; g.gridwidth = 2; form.add(markBtn, g);

        add(form, BorderLayout.NORTH);

        // ---- Table (center) ----
        add(new JScrollPane(table), BorderLayout.CENTER);

        // ---- Buttons (bottom) ----
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton deleteBtn = new JButton("Delete Selected");
        JButton logoutBtn = new JButton("Logout");
        bottom.add(deleteBtn);
        bottom.add(logoutBtn);
        add(bottom, BorderLayout.SOUTH);

        // ---- Actions ----
        markBtn.addActionListener(e -> markAttendance());
        rollField.addActionListener(e -> markAttendance());
        deleteBtn.addActionListener(e -> deleteSelected());
        logoutBtn.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });

        loadFromFile();
    }

    private void markAttendance() {
        String name = nameField.getText().trim();
        String roll = rollField.getText().trim();
        String status = (String) statusBox.getSelectedItem();

        if (name.isEmpty() || roll.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter name and roll number.",
                    "Missing Data", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (name.contains(",") || roll.contains(",")) {
            JOptionPane.showMessageDialog(this, "Please don't use commas.",
                    "Invalid Input", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String today = LocalDate.now().format(DATE_FMT);

        // Prevent duplicate for same roll on same day
        for (int i = 0; i < model.getRowCount(); i++) {
            if (model.getValueAt(i, 1).equals(roll) && model.getValueAt(i, 3).equals(today)) {
                JOptionPane.showMessageDialog(this,
                        "Attendance for roll " + roll + " is already recorded today.",
                        "Duplicate", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
        }

        String time = LocalDateTime.now().format(TIME_FMT);
        model.addRow(new Object[]{name, roll, status, today, time});
        saveToFile();

        nameField.setText("");
        rollField.setText("");
        statusBox.setSelectedIndex(0);
        nameField.requestFocus();
    }

    private void deleteSelected() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a row first.");
            return;
        }
        int ok = JOptionPane.showConfirmDialog(this, "Delete this record?",
                "Confirm", JOptionPane.YES_NO_OPTION);
        if (ok == JOptionPane.YES_OPTION) {
            model.removeRow(row);
            saveToFile();
        }
    }

    private void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(AttendanceApp.FILE_NAME))) {
            for (int i = 0; i < model.getRowCount(); i++) {
                pw.println(model.getValueAt(i, 0) + "," + model.getValueAt(i, 1) + ","
                        + model.getValueAt(i, 2) + "," + model.getValueAt(i, 3) + ","
                        + model.getValueAt(i, 4));
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error saving file: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadFromFile() {
        File f = new File(AttendanceApp.FILE_NAME);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                if (p.length == 5) model.addRow(p);
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error reading file: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
