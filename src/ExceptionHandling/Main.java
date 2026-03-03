package ExceptionHandling;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws OddnumberException{
        int c=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first number:");
        int num1=sc.nextInt();

        System.out.println("Enter second number:");
        int num2=sc.nextInt();

        if(num2%2!=0){
            throw new OddnumberException("Cannot be divided by zero");
        }
        c=num1/num2;
        System.out.println("result "+c);

        System.out.println("progam ended");
    }
}
