package Project;



import java.util.*;

public class Account {
    String accountNum;
    String accountName;
    double balance;

    public Account(String accountNum,String accountName,double balance)
    {
        this.accountNum=accountNum;
        this.accountName=accountName;
        this.balance=balance;
    }

    public double balanceEnquiry()
    {
        return this.balance;
    }

    public void deposit(double amount)
    {
        this.balance+=amount;
        System.out.println("Your amount is deposited successfully.Your total balance is"+balanceEnquiry());
    }


    public void withdraw(double amount)
    {
        if(balance<amount)
        {
            System.out.println("Insufficient balance");
        }
        else{
            balance-=amount;
            System.out.println("withdraw successful. Your total balance is:"+balanceEnquiry());
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Account a=new Account("1092R","Rubish karmacharya",1000);
        System.out.println("World bank Nepal");
        System.out.println("Welcome Rubish Karmacharya");
        System.out.println("Account details:");
        System.out.println("Account num:"+a.accountNum+"| Account name:"+a.accountName+"| Account balance:"+a.balance);

        int choice;
        char option;

        do{
            System.out.println("Enter your choice:");
            System.out.println("(1) ->deposit");
            System.out.println("(2) ->withdraw");
            System.out.println("(3) ->Check balance");
            System.out.println("(0) ->Exit");
            choice =sc.nextInt();

            switch(choice)
            {
                case 1:
                    System.out.println("Enter amount to deposite:");
                    double depoistAmt=sc.nextDouble();
                    a.deposit(depoistAmt);
                    break;

                case 2:
                    System.out.println("Enter amount to withdraw:");
                    double withdrawAmt=sc.nextDouble();
                    // a.withdraw(withdrawAmt);
                    a.withdraw(withdrawAmt);
                    break;

                case 3:
                    System.out.println("Your total balance is:"+a.balanceEnquiry());
                    break;

                case 0:
                    System.out.println("Thank you. Visit again!");
                    break;

                default:
                    System.out.println("Invalid entry");
            }

            if(choice!=0){
                System.out.println("Do you want to continue?");
                System.out.println("To continue presss (Y/y) or to exit press(N/n)");
                option=sc.next().charAt(0);
                if(option=='N'|| option=='n' )
                {
                    System.out.println("Exiting the program!!");
                    break;
                }
            }
        } while(choice!=0);
        sc.close();
    }

}
