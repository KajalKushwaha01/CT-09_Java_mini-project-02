import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PasswordStrengthChecker extends JFrame {
    private JPasswordField passwordField;
    private JLabel strengthLabel;
    private JButton toggleButton;
    private boolean isPasswordVisible = false;

    public PasswordStrengthChecker() {
        setTitle("Password Strength Checker");
        setSize(450, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // Label
        JLabel label = new JLabel("Enter Password:");
        label.setBounds(40, 40, 150, 25);
        add(label);

        // Password Field
        passwordField = new JPasswordField(20);
        passwordField.setBounds(180, 40, 150, 25);
        add(passwordField);

        // Eye icon button
        toggleButton = new JButton("👁");
        toggleButton.setBounds(340, 40, 50, 25);
        toggleButton.setFocusable(false);
        add(toggleButton);

        // Button to check strength
        JButton checkButton = new JButton("Check Strength");
        checkButton.setBounds(150, 90, 150, 30);
        add(checkButton);

        // Label for strength output
        strengthLabel = new JLabel("Strength: ");
        strengthLabel.setBounds(150, 140, 200, 30);
        strengthLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(strengthLabel);

        // Eye icon toggle logic
        toggleButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (isPasswordVisible) {
                    passwordField.setEchoChar('•');
                    toggleButton.setText("👁");
                } else {
                    passwordField.setEchoChar((char) 0);
                    toggleButton.setText("🚫");
                }
                isPasswordVisible = !isPasswordVisible;
            }
        });

        // Button click logic
        checkButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String password = new String(passwordField.getPassword());
                String strength = checkStrength(password);
                strengthLabel.setText("Strength: " + strength);
                updateStrengthColor(strength);
            }
        });

        // Live checking as user types
        passwordField.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                String password = new String(passwordField.getPassword());
                String strength = checkStrength(password);
                strengthLabel.setText("Strength: " + strength);
                updateStrengthColor(strength);
            }
        });
    }

    // Logic for checking password strength
    private String checkStrength(String password) {
        if (password.length() == 0) return "Empty";

        int score = 0;
        if (password.length() >= 8) score++;
        if (password.matches(".*[A-Z].*")) score++;
        if (password.matches(".*[a-z].*")) score++;
        if (password.matches(".*[0-9].*")) score++;
        if (password.matches(".*[!@#$%^&*(),.?\":{}|<>].*")) score++;

        switch (score) {
            case 0: 
            case 1: return "Very Weak";
            case 2: return "Weak";
            case 3: return "Medium";
            case 4: return "Strong";
            case 5: return "Very Strong";
            default: return "Unknown";
        }
    }

    // Change color based on strength
    private void updateStrengthColor(String strength) {
        switch (strength) {
            case "Very Weak":
            case "Weak":
                strengthLabel.setForeground(Color.RED);
                break;
            case "Medium":
                strengthLabel.setForeground(Color.ORANGE);
                break;
            case "Strong":
                strengthLabel.setForeground(new Color(0, 153, 0)); // dark green
                break;
            case "Very Strong":
                strengthLabel.setForeground(new Color(0, 102, 204)); // blue
                break;
            default:
                strengthLabel.setForeground(Color.BLACK);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PasswordStrengthChecker().setVisible(true));
    }
}
