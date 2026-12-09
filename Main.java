public class Main {
    public static void main(String[] args) {
        BankAccount account1 =
                new BankAccount("ACC001", "John Doe", "Savings", 5000);
        BankAccount account2 =
                new BankAccount("ACC002", "Mary Smith", "Current", 3000);
        System.out.println("Initial Account Details");
        account1.displayAccountDetails();
        account2.displayAccountDetails();
        System.out.println("Account Holder: "
                + account1.getAccountHolder());
        System.out.println("Balance: "
                + account1.getBalance());
        account1.setAccountHolder("John Smith");
        System.out.println("\nUpdated Account Information:");
        account1.displayAccountDetails();
        account1.deposit(1000);
        account1.withdraw(2000);
        System.out.println("\nInvalid Transactions:");
        account1.deposit(-500);
        account1.withdraw(-100);
        account1.withdraw(10000);
        System.out.println("\nFinal Account Details:");
        account1.displayAccountDetails();
        account2.displayAccountDetails();
    }
}