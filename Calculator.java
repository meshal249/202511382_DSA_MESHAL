import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener {

    private final JTextField display = new JTextField("0");
    private double firstNumber = 0;
    private String operator = "";
    private boolean startNewNumber = true;

    public Calculator() {
        setTitle("Calculator");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(320, 420);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(5, 5));

        // Display
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setFont(new Font("Arial", Font.BOLD, 28));
        display.setPreferredSize(new Dimension(300, 60));
        add(display, BorderLayout.NORTH);

        // Buttons
        String[] labels = {
            "C", "⌫", "%", "/",
            "7", "8", "9", "*",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "±", "0", ".", "="
        };

        JPanel panel = new JPanel(new GridLayout(5, 4, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        for (String label : labels) {
            JButton btn = new JButton(label);
            btn.setFont(new Font("Arial", Font.BOLD, 20));
            btn.setFocusPainted(false);
            btn.addActionListener(this);
            panel.add(btn);
        }
        add(panel, BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        if (cmd.matches("[0-9]")) {
            if (startNewNumber || display.getText().equals("0")) {
                display.setText(cmd);
            } else {
                display.setText(display.getText() + cmd);
            }
            startNewNumber = false;

        } else if (cmd.equals(".")) {
            if (startNewNumber) {
                display.setText("0.");
                startNewNumber = false;
            } else if (!display.getText().contains(".")) {
                display.setText(display.getText() + ".");
            }

        } else if (cmd.equals("C")) {
            display.setText("0");
            firstNumber = 0;
            operator = "";
            startNewNumber = true;

        } else if (cmd.equals("⌫")) {
            String text = display.getText();
            if (!startNewNumber && text.length() > 1) {
                display.setText(text.substring(0, text.length() - 1));
            } else {
                display.setText("0");
                startNewNumber = true;
            }

        } else if (cmd.equals("±")) {
            double value = Double.parseDouble(display.getText());
            display.setText(format(-value));

        } else if (cmd.equals("%")) {
            double value = Double.parseDouble(display.getText());
            display.setText(format(value / 100));
            startNewNumber = true;

        } else if (cmd.equals("=")) {
            if (!operator.isEmpty()) {
                double second = Double.parseDouble(display.getText());
                display.setText(calculate(firstNumber, second, operator));
                operator = "";
                startNewNumber = true;
            }

        } else { // + - * /
            if (!operator.isEmpty() && !startNewNumber) {
                // chain operations: 2 + 3 + 4
                double second = Double.parseDouble(display.getText());
                String result = calculate(firstNumber, second, operator);
                display.setText(result);
                if (result.equals("Error")) {
                    operator = "";
                    startNewNumber = true;
                    return;
                }
            }
            firstNumber = Double.parseDouble(display.getText());
            operator = cmd;
            startNewNumber = true;
        }
    }

    private String calculate(double a, double b, String op) {
        switch (op) {
            case "+": return format(a + b);
            case "-": return format(a - b);
            case "*": return format(a * b);
            case "/":
                if (b == 0) return "Error";
                return format(a / b);
            default:  return format(b);
        }
    }

    // Show 5 instead of 5.0
    private String format(double value) {
        if (value == (long) value) {
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Calculator().setVisible(true));
    }
}
