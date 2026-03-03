package ExceptionHandling;

import java.util.Scanner;

public class CustomizeException extends Exception{
    CustomizeException (String msg){
        super(msg);
    }


    public static void main(String[] args) {
        String clgName;

        Scanner sc=new Scanner(System.in);
        try {
            System.out.println("Enter college name:");
            clgName = sc.nextLine();

            if (clgName.length() > 50) {
                throw new CustomizeException("name of College name is more than 50 ");
            } else {
                System.out.println("College name : " + clgName);
            }
        }
        catch(CustomizeException e){
            System.out.println("Exception occured!!!!!! "+e.getMessage());

        }

        System.out.println("Program ended successfully!");
    }
}
