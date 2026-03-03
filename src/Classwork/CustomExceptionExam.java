package Classwork;

class MyException extends Exception{
    @Override
    public String toString() {
        return "I am toString";
    }

    @Override
    public String getMessage() {
        return "I am get Message exception";
    }
}
public class CustomExceptionExam {
    public static void main(String[] args) {
        int a=10;
if(a<20) {
    try {
//
        throw new ArithmeticException("I am my exception");
//            System.out.println(div);
    } catch (Exception e) {
            System.out.println(e.toString());
//        System.out.println(e);
//            System.out.println(e.getMessage());
//            e.printStackTrace();
    }
}

    }
}
