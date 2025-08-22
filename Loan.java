public class Loan {
    String type;
    double principal;
    double rate;
    int duration; // months
    String reason;

    double interest;
    double totalRepayable;
    double monthlyEMI;
    double repaid;
    double remaining;
    boolean active;

    public Loan(double principal, double rate, int duration, String reason, String type) {
        this.principal = principal;
        this.rate = rate;
        this.duration = duration;
        this.reason = reason;
        this.type = type;

        this.interest = principal * rate * (duration / 12.0) / 100.0;
        this.totalRepayable = principal + interest;
        this.monthlyEMI = totalRepayable / duration;
        this.repaid = 0;
        this.remaining = totalRepayable;
        this.active = true;
    }

    public void repay(double amount) {
        if (amount <= remaining) {
            repaid += amount;
            remaining -= amount;
            if (remaining <= 0) {
                remaining = 0;
                active = false;
            }
        }
    }
}
