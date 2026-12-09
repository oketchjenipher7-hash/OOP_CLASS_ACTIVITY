package banking;

public class Main {
    public static void main(String[] args) {

        BankAccount account1 = new BankAccount("ACC001", "Alice Wanjiru", "Savings", 5000);
        BankAccount account2 = new BankAccount();   

        account2.setAccountNumber("ACC002");
        account2.setAccountHolder("Brian Otieno");
        account2.setAccountType("Current");

        System.out.println("Account 1 holder: " + account1.getAccountHolder());
        System.out.println("Account 1 balance: " + account1.getBalance());
        System.out.println("Account 2 number: " + account2.getAccountNumber());
        System.out.println("Account 2 type: " + account2.getAccountType());
        System.out.println();

        account1.displayAccountDetails();
        account2.displayAccountDetails();

        System.out.println("\n Valid transactions");
        account1.deposit(2000);
        account1.withdraw(1500);
        account2.deposit(10000);
        account2.withdraw(3000);

        System.out.println("\n Invalid transactions ");
        account1.deposit(-500);       
        account1.withdraw(0);          
        account2.withdraw(50000);      

        BankAccount account3 = new BankAccount("", "", "Savings", -100);
        account1.setAccountHolder("");
        account1.setAccountType("Fixed");

        System.out.println("\n Final account details ");
        account1.displayAccountDetails();
        account2.displayAccountDetails();
        account3.displayAccountDetails();
    }
}