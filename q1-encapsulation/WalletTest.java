
    // Name: Addae Harrison Nartey
// Student ID: 22460173
// Question 1: Encapsulation (WalletTest)

public class WalletTest {
    private static void show(String label, boolean result) {
        System.out.println(label + " -> " + (result ? "SUCCESS" : "REJECTED"));
    }

    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0207654321", "4321");

        show("Deposit 2000 into Ama", ama.deposit(2000));
        show("Deposit -50 into Ama (invalid)", ama.deposit(-50));
        show("Ama withdraws 300 with WRONG pin", ama.withdraw(300, "0000"));
        show("Ama withdraws 300 with correct pin", ama.withdraw(300, "1234"));
        show("Ama transfers 500 to Kofi", ama.transfer(kofi, 500, "1234"));
        show("Ama transfers to null", ama.transfer(null, 100, "1234"));
        show("Ama transfers to herself", ama.transfer(ama, 100, "1234"));
        show("Ama withdraws 5000 (more than balance)", ama.withdraw(5000, "1234"));
        show("Ama deposits 10000", ama.deposit(10000));
        show("Ama withdraws 4500 (breaks daily limit)", ama.withdraw(4500, "1234"));
        show("Ama changes PIN with wrong old PIN", ama.changePin("0000", "5678"));
        show("Ama changes PIN to 5678", ama.changePin("1234", "5678"));
        show("Ama withdraws 100 with OLD pin", ama.withdraw(100, "1234"));
        show("Ama withdraws 100 with NEW pin", ama.withdraw(100, "5678"));

        try {
            new MoMoWallet("Test", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Test", "0241234567", "12");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println();
        System.out.println(ama);
        System.out.println(kofi);
        System.out.println("Ama transactions: " + ama.getTransactionCount());
        System.out.println("Kofi transactions: " + kofi.getTransactionCount());
    }
}

