// Name: Addae Harrison Nartey
// Student ID: 22460173
// Question 1: Encapsulation (MoMoWallet)

import java.util.Locale;

public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.0;

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0");
        }
        if (!isValidPin(pin)) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0;
        this.withdrawnToday = 0;
        this.transactionCount = 0;
    }

    private static boolean isValidPin(String p) {
        return p != null && p.matches("\\d{4}");
    }

    public boolean deposit(double amount) {
        if (!(amount > 0)) {          // also rejects NaN
            return false;
        }
        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin)) return false;                       // wrong PIN
        if (!(amount > 0)) return false;                               // 0 or negative
        if (amount > balance) return false;                            // not enough money
        if (withdrawnToday + amount > DAILY_LIMIT) return false;       // daily limit
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this) return false;
        if (!withdraw(amount, pin)) return false;   // my own withdraw() applies every rule
        to.deposit(amount);                          // receiver's deposit()
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!this.pin.equals(oldPin)) return false;
        if (!isValidPin(newPin)) return false;
        this.pin = newPin;
        return true;
    }

    public String getOwnerName() { return ownerName; }
    public String getPhoneNumber() { return phoneNumber; }
    public double getBalance() { return balance; }
    public int getTransactionCount() { return transactionCount; }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s (%s): GHS %.2f", ownerName, getMaskedPhone(), balance);
    }
}