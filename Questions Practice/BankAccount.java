/*
Write a Java program to create a class called BankAccount with the following instance variables:
- accountHolder
- accountNumber
- balance
Requirements:
1. Make all instance variables private.
2. Create a parameterized constructor to initialize the variables.
3. Create getter methods to access the private variables.
4. Create a method called deposit() that adds money to the balance.
5. Display the account details and updated balance.
*/

public class BankAccount {
    private String accountHolder;
    private long accountNumber;
    private double balance;

    public void Display(String accountHolder, long accountNumber, Double balance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;

    }

    // Getter & setter
    public String getaccountHolder() {
        return accountHolder;
    }

    public void setaccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public long getaccountNumber() {
        return accountNumber;
    }

    public void setaccountNumber(long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getbalance() {
        return balance;
    }

    public void setbalance(double balance) {
        this.balance = balance;
    }

    public static void main(String[] args) {
        BankAccount b = new BankAccount();
        b.setaccountHolder("Babu Rao");
        b.setaccountNumber(1234567890123456389L);
        b.setbalance(1600000);

        System.out.println(b.getaccountHolder());
        System.out.println(b.getaccountNumber());
        System.out.println(b.getbalance());
    }

}
