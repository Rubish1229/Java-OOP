package ExceptionHandling;

import java.util.Scanner;

public class NestedExceptionExample {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int marks[]=new int[3];
        marks[0]=10;
        marks[1]=10;
        marks[2]=10;


        try{
            System.out.println("Enter the index:");

            try{
                int index=sc.nextInt();
                System.out.println(marks[index]);
            }
            catch(ArrayIndexOutOfBoundsException e){
//                System.out.println(e.getMessage());
                System.out.println("Arrayis outof bounds");
            }

        }
        catch(Exception e)
        {
            System.out.println("Ending exception");
        }
    }
}
