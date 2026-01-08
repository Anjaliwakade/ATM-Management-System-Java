import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;

public class ATMSystem {

    // ---------- GLOBAL DATA ----------
    static double balance = 10000;
    static ArrayList<String> transactions = new ArrayList<>();

    // ---------- MAIN ----------
    public static void main(String[] args) {
        loginScreen();
    }

    // ---------- LOGIN SCREEN ----------
    static void loginScreen() {

        JFrame frame = new JFrame("ATM Login");
        frame.setSize(400, 300);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 60, 100, 30);
        frame.add(userLabel);

        JTextField userText = new JTextField();
        userText.setBounds(150, 60, 150, 30);
        frame.add(userText);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 110, 100, 30);
        frame.add(passLabel);

        JPasswordField passText = new JPasswordField();
        passText.setBounds(150, 110, 150, 30);
        frame.add(passText);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(150, 170, 100, 30);
        frame.add(loginBtn);

        loginBtn.addActionListener(e -> {
            String user = userText.getText();
            String pass = new String(passText.getPassword());

            if (user.equals("admin") && pass.equals("1234")) {
                JOptionPane.showMessageDialog(frame, "Login Successful");
                frame.dispose();
                atmMenu();
            } else {
                JOptionPane.showMessageDialog(frame, "Invalid Username or Password");
            }
        });

        frame.setVisible(true);
    }

    // ---------- ATM DASHBOARD ----------
    static void atmMenu() {

        JFrame frame = new JFrame("ATM Dashboard");
        frame.setSize(400, 350);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JButton balanceBtn = new JButton("Check Balance");
        balanceBtn.setBounds(120, 40, 150, 30);
        frame.add(balanceBtn);

        JButton depositBtn = new JButton("Deposit");
        depositBtn.setBounds(120, 90, 150, 30);
        frame.add(depositBtn);

        JButton withdrawBtn = new JButton("Withdraw");
        withdrawBtn.setBounds(120, 140, 150, 30);
        frame.add(withdrawBtn);

        JButton historyBtn = new JButton("Transaction History");
        historyBtn.setBounds(120, 190, 150, 30);
        frame.add(historyBtn);

        JButton exitBtn = new JButton("Exit");
        exitBtn.setBounds(120, 240, 150, 30);
        frame.add(exitBtn);

        // ---------- ACTIONS ----------

        balanceBtn.addActionListener(e ->
            JOptionPane.showMessageDialog(frame, "Current Balance: ₹" + balance)
        );

        depositBtn.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(frame, "Enter deposit amount:");
            try {
                double amount = Double.parseDouble(input);
                if (amount <= 0) throw new Exception();

                balance += amount;
                transactions.add("Deposited ₹" + amount);

                JOptionPane.showMessageDialog(frame, "Deposit Successful");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid Amount");
            }
        });

        withdrawBtn.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(frame, "Enter withdrawal amount:");
            try {
                double amount = Double.parseDouble(input);

                if (amount <= 0 || amount > balance) {
                    JOptionPane.showMessageDialog(frame, "Insufficient Balance");
                } else {
                    balance -= amount;
                    transactions.add("Withdrawn ₹" + amount);
                    JOptionPane.showMessageDialog(frame, "Withdrawal Successful");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid Amount");
            }
        });

        historyBtn.addActionListener(e -> {
            if (transactions.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "No transactions yet");
            } else {
                StringBuilder history = new StringBuilder();
                for (String t : transactions) {
                    history.append(t).append("\n");
                }
                JOptionPane.showMessageDialog(
                        frame,
                        history.toString(),
                        "Transaction History",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        exitBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, "Thank you for using ATM");
            frame.dispose();
        });

        frame.setVisible(true);
    }
}


/////////////////////////////////////
