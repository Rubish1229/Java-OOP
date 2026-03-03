package LabReport;
import java.util.*;

public class Lab_1 {
    public static void main(String[] args) {
     double height,base,area;
     Scanner sc=new Scanner(System.in);
        System.out.println("Enter height:");
        height=sc.nextDouble();
        System.out.println("Enter base:");
        base=sc.nextDouble();
        area=0.5*(base*height);
        System.out.println("Area is: "+area);
    }
}
