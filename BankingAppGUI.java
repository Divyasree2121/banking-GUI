import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class BankingAppGUI {

    private JFrame frame;
    private UserManager userManager;
    private User currentUser;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BankingAppGUI().showLoginScreen());
    }

    public BankingAppGUI() {
        userManager = new UserManager();
    }

    private void showLoginScreen() {
        frame = new JFrame("Banking System - Login");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(350, 250);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setBounds(30, 30, 80, 25);
        panel.add(lblUsername);

        JTextField txtUsername = new JTextField(20);
        txtUsername.setBounds(120, 30, 165, 25);
        panel.add(txtUsername);

        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setBounds(30, 70, 80, 25);
        panel.add(lblPassword);

        JPasswordField txtPassword = new JPasswordField(20);
        txtPassword.setBounds(120, 70, 165, 25);
        panel.add(txtPassword);

        JButton btnLogin = new JButton("Login");
        btnLogin.setBounds(30, 120, 120, 30);
        panel.add(btnLogin);

        JButton btnRegister = new JButton("Register");
        btnRegister.setBounds(165, 120, 120, 30);
        panel.add(btnRegister);

        frame.add(panel);
        frame.setVisible(true);

        btnLogin.addActionListener(e -> {
            String username = txtUsername.getText().trim();
            String password = new String(txtPassword.getPassword());

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter username and password.");
                return;
            }

            User user = userManager.loginUser(username, password);
            if (user != null) {
                currentUser = user;
                JOptionPane.showMessageDialog(frame, "Login successful!");
                frame.dispose();
                showDashboard();
            } else {
                JOptionPane.showMessageDialog(frame, "Invalid credentials!");
            }
        });

        btnRegister.addActionListener(e -> {
            String username = txtUsername.getText().trim();
            String password = new String(txtPassword.getPassword());

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter username and password.");
                return;
            }

            if (userManager.registerUser(username, password)) {
                userManager.saveUsers();
                JOptionPane.showMessageDialog(frame, "Registration successful! You can now login.");
            } else {
                JOptionPane.showMessageDialog(frame, "Username already exists. Try another.");
            }
        });
    }

    private void showDashboard() {
        frame = new JFrame("Banking System - Dashboard (" + currentUser.username + ")");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 500);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel lblBalance = new JLabel("Balance: ₹" + String.format("%.2f", currentUser.balance));
        lblBalance.setBounds(20, 10, 300, 25);
        lblBalance.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(lblBalance);

        // Loan Application Section
        JLabel lblLoanTitle = new JLabel("Apply for Loan");
        lblLoanTitle.setBounds(20, 50, 150, 25);
        lblLoanTitle.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(lblLoanTitle);

        JLabel lblLoanType = new JLabel("Loan Type:");
        lblLoanType.setBounds(20, 90, 80, 25);
        panel.add(lblLoanType);

        String[] loanTypes = {"Personal", "Home", "Car", "Education"};
        JComboBox<String> cbLoanType = new JComboBox<>(loanTypes);
        cbLoanType.setBounds(100, 90, 120, 25);
        panel.add(cbLoanType);

        JLabel lblAmount = new JLabel("Amount (₹):");
        lblAmount.setBounds(20, 130, 80, 25);
        panel.add(lblAmount);

        JTextField txtAmount = new JTextField();
        txtAmount.setBounds(100, 130, 120, 25);
        panel.add(txtAmount);

        JLabel lblRate = new JLabel("Interest Rate (%):");
        lblRate.setBounds(20, 170, 120, 25);
        panel.add(lblRate);

        JTextField txtRate = new JTextField();
        txtRate.setBounds(140, 170, 80, 25);
        panel.add(txtRate);

        JLabel lblDuration = new JLabel("Duration (months):");
        lblDuration.setBounds(20, 210, 130, 25);
        panel.add(lblDuration);

        JTextField txtDuration = new JTextField();
        txtDuration.setBounds(140, 210, 80, 25);
        panel.add(txtDuration);

        JLabel lblReason = new JLabel("Reason:");
        lblReason.setBounds(20, 250, 80, 25);
        panel.add(lblReason);

        JTextField txtReason = new JTextField();
        txtReason.setBounds(100, 250, 200, 25);
        panel.add(txtReason);

        JButton btnApplyLoan = new JButton("Apply");
        btnApplyLoan.setBounds(100, 290, 120, 30);
        panel.add(btnApplyLoan);

        // Loan summary display area
        JTextArea loanSummaryArea = new JTextArea();
        loanSummaryArea.setBounds(320, 50, 250, 350);
        loanSummaryArea.setEditable(false);
        loanSummaryArea.setBorder(BorderFactory.createTitledBorder("Loan Summary"));
        panel.add(loanSummaryArea);

        // Show all loans summary
        JButton btnShowLoans = new JButton("Show All Loans");
        btnShowLoans.setBounds(350, 410, 150, 30);
        panel.add(btnShowLoans);

        JButton btnLogout = new JButton("Logout");
        btnLogout.setBounds(480, 410, 80, 30);
        panel.add(btnLogout);

        frame.add(panel);
        frame.setVisible(true);

        btnApplyLoan.addActionListener(e -> {
            try {
                double amount = Double.parseDouble(txtAmount.getText().trim());
                double rate = Double.parseDouble(txtRate.getText().trim());
                int duration = Integer.parseInt(txtDuration.getText().trim());
                String reason = txtReason.getText().trim();
                String type = (String) cbLoanType.getSelectedItem();

                if (amount <= 0 || rate <= 0 || duration <= 0 || reason.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter valid loan details.");
                    return;
                }

                String response = currentUser.applyLoan(amount, rate, duration, reason, type);
                userManager.saveUsers();
                lblBalance.setText("Balance: ₹" + String.format("%.2f", currentUser.balance));
                JOptionPane.showMessageDialog(frame, response);

                // Clear inputs
                txtAmount.setText("");
                txtRate.setText("");
                txtDuration.setText("");
                txtReason.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Please enter valid numeric values.");
            }
        });

        btnShowLoans.addActionListener(e -> {
            ArrayList<Loan> loans = currentUser.loans;
            if (loans.isEmpty()) {
                loanSummaryArea.setText("No loans taken yet.");
                return;
            }
            StringBuilder sb = new StringBuilder();
            int idx = 1;
            for (Loan l : loans) {
                sb.append("Loan #" + idx++ + "\n");
                sb.append("Type: " + l.type + "\n");
                sb.append(String.format("Principal: ₹%.2f\n", l.principal));
                sb.append(String.format("Rate: %.2f%%\n", l.rate));
                sb.append("Duration: " + l.duration + " months\n");
                sb.append(String.format("Interest: ₹%.2f\n", l.interest));
                sb.append(String.format("Total Repayable: ₹%.2f\n", l.totalRepayable));
                sb.append(String.format("EMI: ₹%.2f\n", l.monthlyEMI));
                sb.append(String.format("Repaid: ₹%.2f\n", l.repaid));
                sb.append(String.format("Remaining: ₹%.2f\n", l.remaining));
                sb.append("Status: " + (l.active ? "Active" : "Closed") + "\n\n");
            }
            loanSummaryArea.setText(sb.toString());
        });

        btnLogout.addActionListener(e -> {
            currentUser = null;
            frame.dispose();
            showLoginScreen();
        });
    }
}
