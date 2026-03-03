package Practise;

import java.util.Scanner;

public class ExceptionExample1 extends Exception{
    ExceptionExample1 (String msg){
        super(msg);
    }
    public static void main(String[] args) throws ExceptionExample1 {
        Scanner sc=new Scanner(System.in);
        int arr[]=new int[5];
        int count=0;


        while(count<5){
           try {
               System.out.println("Enter index number:");
               int index = sc.nextInt();

               if(index<0 || index>=arr.length){
                   throw new ExceptionExample1("Error has been occured");

               }
               System.out.println("The index is " + arr[index]);


           }

           catch (ExceptionExample1 e) {

               System.out.println(e.getMessage());



           }

            count++;

        }

    }
}
