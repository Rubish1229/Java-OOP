package Chalenges;

import java.util.Scanner;

public class Primenumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number : ");
        int num = sc.nextInt();
        boolean func = isPrime(num);
        if (func) {
            System.out.println("Prime num");
        }
        System.out.println("Composite num");

    }

    public static boolean isPrime(int a) {
        for (int i = 2; i < a; i++) {
            if (a % i == 0) {
                return false;

            }

        }
        return true;

    }

}
