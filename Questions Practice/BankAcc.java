/*
Create a Java program with a parent class called BankAccount.

Requirements:

1. Declare private instance variables:
- accountHolder (String)
- accountNumber (int)
- balance (double) 

2. Create a parameterized constructor to initialize all variables.

3. Create methods:
- deposit(double amount) – Add money to the balance.
- withdraw(double amount) – Deduct money if sufficient balance is available.
- displayBalance() – Display the current balance.
4. Create a child class called SavingsAccount that inherits BankAccount.

5. Add an additional instance variable interestRate.

6. Create a method calculateInterest() that calculates interest on the current balance.

7. Create an object of SavingsAccount and test deposit, withdrawal, and interest calculation.

*/

public class BankAcc {
    private String accountHolder;
    private int accountNumber;
    private double balance;
    int money = 0;

    public void BankAcc(String accountHolder, int accountNumber, double balance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;

    }

    // Getter & setter
    public String getAcHolder() {
        return accountHolder;
    }

    public void setAcHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public int getAcNumber() {
        return accountNumber;
    }

    public void setAcNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    // methods
    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    // method deposit
    public void deposit(double amt) {
        balance += amt;
        System.out.println("your deposit balance is: " + balance);

    }
    // method withdraw

    public void withdraw(double amt) {
        if (balance >= amt && amt > 0) {
            balance -= amt;
            System.out.println("Withdrawn successfull!  with withdrawn: " + amt);
        } else {
            System.out.println("Insufficent Balance. You have only: Rs !!!" + balance);
        }

    }

    public void Display() {
        System.out.println("The current balance is: " + balance);

    }

    // child class
    class SavingsAccount extends BankAcc {
        Double interestRate;
    }

    public double calculateInterest(double interestRate) {
        return getBalance() * interestRate / 100;
    }

    public static void main(String[] args) {
        BankAcc b = new BankAcc();
        b.deposit(100000.00);
        b.withdraw(80000);
        b.calculateInterest(0.5);
        b.Display();

    }

}