package LabReport;
import java.util.Scanner;
public class Lab_7 {
    public static void findRoots(double a, double b, double c) {
        double discriminant = b * b - 4 * a * c;
        double root1, root2, realPart, imagPart;

        if (discriminant > 0) {
            root1 = (-b - Math.sqrt(discriminant)) / (2 * a);
            root2 = (-b + Math.sqrt(discriminant)) / (2 * a);
            System.out.printf("The two roots are: %f and %f%n", root1, root2);
        } else if (discriminant == 0) {
            root1 = -b / (2 * a);
            System.out.printf("The one root is: %f%n", root1);
        } else {
            realPart = -b / (2 * a);
            imagPart = Math.sqrt(-discriminant) / (2 * a);
            System.out.printf("The roots are: %f + %fi and %.f - %fi%n",
                    realPart, imagPart, realPart, imagPart);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("For a: ");
        double a = scanner.nextDouble();

        System.out.print("For b: ");
        double b = scanner.nextDouble();

        System.out.print("For c: ");
        double c = scanner.nextDouble();

        if (a == 0) {
            System.out.println("Invalid input. Coefficient 'a' cannot be zero for a quadratic equation.");
        } else {
            findRoots(a, b, c);
        }

        scanner.close();
    }
}

