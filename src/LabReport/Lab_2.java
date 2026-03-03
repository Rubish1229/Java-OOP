package LabReport;

import java.util.Scanner;

public class Lab_2 {

        public static void main(String[] args) {
            double radius,area;
            double PI=3.14;
            Scanner sc=new Scanner(System.in);
            System.out.println("Enter radius:");
            radius=sc.nextDouble();

            area=PI*radius*radius;
            System.out.println("Area is: "+area);
        }
    }


