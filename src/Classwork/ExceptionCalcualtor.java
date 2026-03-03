package Classwork;

import java.util.Scanner;

class inputException extends Exception{
   public inputException(String message){
       super(message);
   }
}

class divideByZeroException extends Exception{
    public divideByZeroException(String message)
    {
        super(message);
    }
}
class maxInputException extends Exception{
    public  maxInputException(String message){
        super(message);
    }
}

class maxMultipleException extends Exception{
    public  maxMultipleException(String message)
    {
        super(message);
    }
}

class calc{
    public int add(int a,int b)throws inputException{
        if(a==8||b==9){
            throw new inputException("8 or 9 cannot be used");
        }
        return a+b;
    }
    public int subt(int a,int b) throws maxInputException
    {
        if(a>888||b>888){
            throw new maxInputException("max size has reached  ! ");
        }
        return a-b;
    }

    public int mult(int a,int b) throws maxMultipleException {
        if (a * b > 1000) {
            throw new maxMultipleException("a*b product is max");
        }
        return a*b;
    }

    public int div(int a,int b) throws divideByZeroException{
        if(b==0)
        {
            throw new divideByZeroException("cannot be divided by zeroooooo");
        }
        return a/b;
    }
}


public class ExceptionCalcualtor {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        calc c=new calc();
    try {
        //can only run one exception at a time
        System.out.println("Addition : " + c.add(8, 9));
        System.out.println( "Subtraction : "+c.subt(100,1000));
        System.out.println("Multiplication : "+c.mult(1000,99999));
        System.out.println("Division : "+c.div(12,0));
    }
    catch (Exception e)
    {
        System.out.println(e.getMessage());
    }

    }
}
