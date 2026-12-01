/*
## Exercise 08 — Bank Account

**Concepts:** Encapsulation and access modifiers.

Create a `BankAccount` class with the following attributes:

- Account number
- Account holder
- Account balance

Implement methods for:

- Depositing money.
- Withdrawing money.
- Checking the account balance.
*/

public class ExerciseEight {
    
    public static void main(String[] args) {
        
        BankAccount dtb = new BankAccount("10036464", "Arthur", 10000);
        // dtb.deposit(10000000);
        // dtb.withdraw(2);
        dtb.checkBalance();
        dtb.setAccountNumber("505050");
        System.out.println(dtb.getAccountNumber());
        // dtb.accountBalance; You cannot access private fields like this
        // dtb.accountBalance = 0;
        // System.out.println(dtb.accountBalance);
        // dtb.setAccountBalance(10000);
        // System.out.println(dtb.getAccountBalance());
        dtb.withdraw(500000);
    }
}

class BankAccount {

    // to encapsulate, make the attributes private
    private String accountNumber; 
    private String accountHolder;
    private int accountBalance;

    public BankAccount(String accountNumber, String accountHolder, int accountBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.accountBalance = accountBalance;
    }

    public void deposit(int amount) {
        this.accountBalance = this.accountBalance + amount;
    }

    public void withdraw(int amount) {
        if (amount > this.accountBalance) {
            System.out.println("You don't have enough money!");
            return;
        }
        this.accountBalance = this.accountBalance - amount;
    }

    public void checkBalance() {
        System.out.println(this.accountBalance);
    }

    // getters get the attribute value and return it
    public String getAccountNumber() {
        return this.accountNumber;
    }

    // setters set the attribute value
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setAccountBalance(int amount) {
        if (amount < 0) {
            return;
        }

        this.accountBalance = amount;
    }

    public int getAccountBalance() {
        
        return this.accountBalance;
    }
}