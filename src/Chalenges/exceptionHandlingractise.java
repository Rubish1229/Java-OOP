package Chalenges;

import java.util.Scanner;

public class exceptionHandlingractise {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number : ");
        int num1 = sc.nextInt();
        System.out.println("Enter second number : ");
        int num2 = sc.nextInt();
        try {
            float res = num1 / num2;
            System.out.println("Result is: " + res);
        } catch (ArithmeticException e) {
            System.out.println("message: 000 ! ! ! " + e.getMessage());

        }

    }
}
