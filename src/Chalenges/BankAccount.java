package Chalenges;

import Abstraction.Bank;

class BankAccounts {
    private String accNum;
    private String accHolder;
    private double balance;

    public BankAccounts(String accNum, String accHolder, double balance) {
        this.accNum = accNum;
        this.accHolder = accHolder;
        this.balance = balance;
    }

    public void deposit(double amt) {
        balance = +amt;
    }

    public double withdraw(double amt) {
        if (amt > balance) {
            System.out.println("Cannot withdraw amount!!!");
        } else {
            balance -= amt;

        }
        return amt;
    }

    public double check()
    {
        return balance;
    }
}
public class BankAccount{
    public static void main(String[] args) {
    BankAccounts b=new BankAccounts("hello","123",1000);
    b.withdraw(9999);
    b.deposit(111);
        System.out.println("your balance is : "+b.check());
    }
    }

