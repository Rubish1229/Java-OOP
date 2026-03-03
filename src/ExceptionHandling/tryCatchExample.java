package ExceptionHandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class tryCatchExample {
    public static void main(String[] args) {
        int c=0;
        Scanner sc=new Scanner(System.in);
        try{
            System.out.println("Enter first num:");
            int a= sc.nextInt();

            System.out.println("Enter second num:");
            int b= sc.nextInt();

             c=a/b;



        }
        catch(InputMismatchException e){
            System.out.println("Brother give correct input..");
            System.out.println(e.getMessage());
        }
        catch (ArithmeticException e){
            System.out.println("Number cannot be divided by zero");
            System.out.println(e.getMessage());
            e.printStackTrace(); // exception shows also code runs completely and don't terminate.
        }
        finally {
            System.out.println("I am Finally");
        }

        System.out.println("Result:"+c);
        System.out.println("Program ended");
    }
}
