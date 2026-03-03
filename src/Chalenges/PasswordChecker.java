package Chalenges;

import java.util.Scanner;

public class PasswordChecker {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String original="abc";
        do {
            System.out.println("Enter your pass");
            String pass = sc.next();

            if (pass.equals(original)) {
                System.out.println("Password matched");
                break;
            }
            System.out.println("Password not matched");
        }while(true);
    }
}
