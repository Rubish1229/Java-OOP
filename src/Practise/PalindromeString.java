package Practise;
import java.util.Scanner;

class Pal {
    public static boolean isPalindrome(String str) {
        // Convert to lowercase for case-insensitive comparison
        str = str.toLowerCase();

        // Reverse the string
        String reversed = new StringBuilder(str).reverse().toString();

        // Compare original and reversed strings
        return str.equals(reversed);
    }
}

public class PalindromeString {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        // Correct method call using the class name
        if (Pal.isPalindrome(input)) {
            System.out.println("Palindrome!");
        } else {
            System.out.println("Not a Palindrome!");
        }

        scanner.close();
    }
}
