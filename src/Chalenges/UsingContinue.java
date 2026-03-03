package Chalenges;

import java.sql.SQLOutput;
import java.util.Scanner;

//wap to summ all posotive umbers and skip negative nuber;
public class UsingContinue {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int result=0;
        while(true){
            System.out.println("Enter a number  : ");
            int num=sc.nextInt();
            if(num%2!=0){
                continue;
            }
            System.out.println("even num"+num);
        }

    }
}
