package SwingEmail;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;

public class EmailSenderUI extends JFrame {

    private JTextField senderField;
    private JTextField receiverField;
    private JTextField subjectField;
    private JTextArea messageArea;
    private JButton sendButton, clearButton;
    private JLabel statusLabel;

    public EmailSenderUI() {
        initializeUI();
    }

    private void initializeUI() {
        // Basic frame setup
        setTitle("📧 Email Sender Application");
        setSize(650, 520);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel with light background
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(new Color(245, 247, 250));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        setContentPane(mainPanel);

        // Gradient Header Panel
        JPanel headerPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(52, 152, 219),
                        getWidth(), getHeight(), new Color(41, 128, 185));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        headerPanel.setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("📨 Email Sender", JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(new EmptyBorder(10, 0, 15, 0));

        headerPanel.add(titleLabel, BorderLayout.CENTER);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Form panel
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBackground(new Color(245, 247, 250));
        formPanel.setBorder(new EmptyBorder(20, 10, 20, 10));

        senderField = new JTextField();
        receiverField = new JTextField();
        subjectField = new JTextField();
        messageArea = new JTextArea(6, 20);

        formPanel.add(new JLabel("Sender Email:"));
        formPanel.add(senderField);

        formPanel.add(new JLabel("Receiver Email:"));
        formPanel.add(receiverField);

        formPanel.add(new JLabel("Subject:"));
        formPanel.add(subjectField);

        formPanel.add(new JLabel("Message:"));
        formPanel.add(new JScrollPane(messageArea));

        mainPanel.add(formPanel, BorderLayout.CENTER);

        // Button panel with modern buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonPanel.setBackground(new Color(245, 247, 250));

        clearButton = new JButton("🧹 Clear");
        styleButton(clearButton, new Color(231, 76, 60), Color.WHITE);

        sendButton = new JButton("🚀 Send Email");
        styleButton(sendButton, new Color(46, 204, 113), Color.WHITE);

        buttonPanel.add(clearButton);
        buttonPanel.add(sendButton);

        // Status panel
        JPanel statusPanel = new JPanel(new BorderLayout());
        statusPanel.setBackground(new Color(245, 247, 250));
        statusPanel.setBorder(new EmptyBorder(10, 0, 0, 0));

        statusLabel = new JLabel("✅ Ready to send email", JLabel.LEFT);
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        statusLabel.setForeground(new Color(44, 62, 80));
        statusPanel.add(statusLabel, BorderLayout.WEST);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(new Color(245, 247, 250));
        bottomPanel.add(statusPanel, BorderLayout.NORTH);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        // Action Listeners
        sendButton.addActionListener(this::sendEmail);
        clearButton.addActionListener(e -> clearFields());
    }

    // Helper method to style buttons
    private void styleButton(JButton button, Color bg, Color fg) {
        button.setBackground(bg);
        button.setForeground(fg);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    // Action: Send Email (dummy for now)
    private void sendEmail(ActionEvent e) {
        String sender = senderField.getText();
        String receiver = receiverField.getText();
        String subject = subjectField.getText();
        String message = messageArea.getText();

        if (sender.isEmpty() || receiver.isEmpty() || subject.isEmpty() || message.isEmpty()) {
            statusLabel.setText("⚠️ Please fill in all fields!");
            statusLabel.setForeground(Color.RED);
            return;
        }

        // TODO: Hook into JavaMail API here
        JOptionPane.showMessageDialog(this, "Email Sent Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        statusLabel.setText("✅ Email sent successfully!");
        statusLabel.setForeground(new Color(39, 174, 96));
    }

    // Action: Clear form
    private void clearFields() {
        senderField.setText("");
        receiverField.setText("");
        subjectField.setText("");
        messageArea.setText("");
        statusLabel.setText("✅ Ready to send email");
        statusLabel.setForeground(new Color(44, 62, 80));
    }

    // Main method
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EmailSenderUI().setVisible(true));
    }
}

