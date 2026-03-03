package LabReport;

public class Lab_11 {
    public static void main(String[] args) {
        int i, j, k, n = 4;
        for (i = 1; i <= n; i++) {
            for (j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            for (k = 1; k <= i; k++) {
                System.out.print(i + " ");
            }
            System.out.println(" ");
        }
        }
    }
