public class DigitalWallet {
    private int walletId;
    private String username;
    private double balance;
    private double paymentLimit;
    private static int idGenerator = 1;

    public DigitalWallet() {
        walletId = idGenerator++;
        username = "Unknown";
        balance = 0;
        paymentLimit = 3000;
    }

    public DigitalWallet(String username, double balance, double paymentLimit) {
        this();
        setUsername(username);
        setPaymentLimit(paymentLimit);
        this.balance = 0;
        if (balance >= 0 && Double.isFinite(balance)) {
            this.balance = balance;
        }
    }

    public int getWalletId() {
        return walletId;
    }

    public String getUsername() {
        return username;
    }

    public double getBalance() {
        return balance;
    }

    public double getPaymentLimit() {
        return paymentLimit;
    }

    public void setUsername(String value) {
        if (value != null && !value.trim().isEmpty()) {
            this.username = value;
        }
    }

    public void setPaymentLimit(double value) {
        if (value > 0 && Double.isFinite(value)) {
            paymentLimit = value;
        }
    }

}