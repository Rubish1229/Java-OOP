package LabReport;

public class Lab_13 {
    public static void main(String[] args) {
        int i, j, n = 6;

        for (i = n; i >= 1; i--) {
            // Print spaces
            for (j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // Print stars
            for (j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
