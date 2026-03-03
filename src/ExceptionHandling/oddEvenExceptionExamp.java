package ExceptionHandling;

import java.util.*;
public class oddEvenExceptionExamp extends Exception{
    oddEvenExceptionExamp (String msg){
        super(msg);
    }
//    @Override
//    public String getMessage(){
//        return "Oddnumber cannot be the answer";
//    }
    public static void main(String[] args) throws oddEvenExceptionExamp {
        int num1;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter num1:");
        num1=sc.nextInt();



        try{
            if(num1%2==0){
                System.out.println("Even number");
            }
            else{
                throw new oddEvenExceptionExamp("Exception : odd number");
            }
        }
        catch(oddEvenExceptionExamp e){
            System.out.println(e.getMessage());
        }


        System.out.println("program ended");
    }
}
