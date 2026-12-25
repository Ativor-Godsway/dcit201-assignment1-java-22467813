// Name: Ativor Godsway Kwabla
// Student ID: 22467813
// Question 1: Encapsulation - test program

public class WalletTest {

    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "4321");

        System.out.println("--- Deposits ---");
        System.out.println("Ama deposits 8000 (expect true): " + ama.deposit(8000));
        System.out.println("Ama deposits -50 (expect false): " + ama.deposit(-50));
        System.out.println("Ama deposits 0 (expect false): " + ama.deposit(0));

        System.out.println("--- Withdrawals ---");
        System.out.println("Wrong PIN (expect false): " + ama.withdraw(100, "0000"));
        System.out.println("Amount of 0 (expect false): " + ama.withdraw(0, "1234"));
        System.out.println("Withdraw 1000 (expect true): " + ama.withdraw(1000, "1234"));
        System.out.println("More than balance (expect false): " + ama.withdraw(20000, "1234"));

        System.out.println("--- Transfers ---");
        System.out.println("Ama sends Kofi 1500 (expect true): " + ama.transfer(kofi, 1500, "1234"));
        System.out.println("Null receiver (expect false): " + ama.transfer(null, 100, "1234"));
        System.out.println("Same wallet (expect false): " + ama.transfer(ama, 100, "1234"));

        // Ama has taken out 1000 + 1500 = 2500 today and still has 5500,
        // so 3000 is within her balance but goes above the 5000 limit
        System.out.println("--- Daily limit ---");
        System.out.println("Withdraw 3000 (expect false): " + ama.withdraw(3000, "1234"));
        System.out.println("Transfer 3000 (expect false): " + ama.transfer(kofi, 3000, "1234"));
        System.out.println("Withdraw 2500, exactly at limit (expect true): " + ama.withdraw(2500, "1234"));

        System.out.println("--- PIN change ---");
        System.out.println("Wrong old PIN (expect false): " + kofi.changePin("1111", "5678"));
        System.out.println("New PIN too short (expect false): " + kofi.changePin("4321", "56"));
        System.out.println("Correct change (expect true): " + kofi.changePin("4321", "5678"));
        System.out.println("Withdraw with old PIN (expect false): " + kofi.withdraw(200, "4321"));
        System.out.println("Withdraw with new PIN (expect true): " + kofi.withdraw(200, "5678"));

        System.out.println("--- Invalid wallets ---");
        try {
            new MoMoWallet("Yaw", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Yaw", "0551234567", "12a4");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("--- Final wallets ---");
        System.out.println(ama + " | Transactions: " + ama.getTransactionCount());
        System.out.println(kofi + " | Transactions: " + kofi.getTransactionCount());
    }
}
