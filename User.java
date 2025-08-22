import java.util.ArrayList;

public class User {
    String username;
    String password;
    double balance;
    ArrayList<Loan> loans;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.balance = 10000; // initial balance
        this.loans = new ArrayList<>();
    }

    public boolean checkPassword(String pw) {
        return password.equals(pw);
    }

    public String applyLoan(double amount, double rate, int duration, String reason, String type) {
        Loan loan = new Loan(amount, rate, duration, reason, type);
        loans.add(loan);
        balance += amount; // loan credited to balance
        return "Loan applied successfully! Amount credited: ₹" + String.format("%.2f", amount);
    }
}
