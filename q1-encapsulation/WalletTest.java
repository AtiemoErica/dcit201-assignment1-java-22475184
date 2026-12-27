// Name: Erica | Student ID: 22475184 | Question 1: Encapsulation

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet wallet1 = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Kwame Boateng", "0209876543", "4321");

        // 1. Valid deposit
        System.out.println("Valid deposit: " + wallet1.deposit(6000.0));

        // 2. Invalid deposit
        System.out.println("Invalid deposit (-50): " + wallet1.deposit(-50.0));
        System.out.println("Invalid deposit (0): " + wallet1.deposit(0.0));

        // 3. Withdrawal with wrong PIN
        System.out.println("Wrong PIN withdraw: " + wallet1.withdraw(200.0, "9999"));

        // 4. Successful withdrawal
        System.out.println("Valid withdraw (500): " + wallet1.withdraw(500.0, "1234"));

        // 5. Transfer between the two wallets
        System.out.println("Transfer (1000): " + wallet1.transfer(wallet2, 1000.0, "1234"));

        // 6. Withdrawal larger than balance
        System.out.println("Over-balance withdraw: " + wallet2.withdraw(5000.0, "4321"));

        // 7. Withdrawal that breaks daily limit (5000.0)
        System.out.println("Daily limit breach withdraw (4000): " + wallet1.withdraw(4000.0, "1234"));

        // 8. PIN change
        System.out.println("Change PIN (valid): " + wallet1.changePin("1234", "5678"));
        System.out.println("Withdraw with new PIN (200): " + wallet1.withdraw(200.0, "5678"));

        // 9. Invalid phone number caught
        try {
            new MoMoWallet("Test User", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone: " + e.getMessage());
        }

        // 10. Print both wallets at the end
        System.out.println(wallet1);
        System.out.println(wallet2);
        System.out.println("Wallet 1 tx count: " + wallet1.getTransactionCount());
        System.out.println("Wallet 2 tx count: " + wallet2.getTransactionCount());
    }
}