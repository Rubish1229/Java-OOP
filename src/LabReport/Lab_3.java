package LabReport;

import java.util.Scanner;

public class Lab_3 {
    public static void main(String[] args) {
        double radius, perimeter;
        double PI = 3.14;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter radius:");
        radius = sc.nextDouble();

        perimeter=2*PI*radius;
        System.out.println("Perimeter :"+perimeter);

    }
}
