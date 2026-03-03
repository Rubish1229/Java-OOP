package LabReport;
class Account{
    private String id;
    private String name;
    private int balance=0;

    public Account(String id,String name){
        this.id=id;
        this.name=name;
    }
    public Account(String id,String name,int balance){
        this.id=id;
        this.name=name;
        this.balance=balance;
    }
    public String getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public int getBalance(){
        return balance;
    }
    public int credit(int amount){
       balance=balance+amount;
       return balance;
    }
    public int debit(int amount){
        if(balance>=amount){
            balance-=amount;

        }
        else{
            System.out.println("Amount exceeded balance");
        }
        return balance;
    }
    public int transferTo(Account another,int amount){
        if(balance>=amount){
            balance-=amount;
            another.balance+=amount;
        }
        else{
            System.out.println("Amount exceeded balance");
        }
        return balance;
    }

    public String toString(){
        return "Account[id=" + id + ",name=" + name + ",balance=" + balance + "]";
    }


}
public class Lab_3_5 {
    public static void main(String[] args) {
        Account a=new Account("1111","Rubish",1000);
        Account b=new Account("10","Ram");

        System.out.println("Balance : "+a.getBalance());
        System.out.println("Balance credited : "+a.credit(1000));
        System.out.println("Balance debited : "+a.debit(500));
        System.out.println(a.transferTo(b,200));
        System.out.println("Updated balance : " +a.getBalance());

    }
}
