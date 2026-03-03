package ExceptionHandling;

public class throwExceptionExample {
    //throws::use exception in method
    public static void validate(int age) throws ArithmeticException{
        if(age<18)
        {
            throw new ArithmeticException("Not eligible to vote");
        }
    }
    public static void main(String[] args) {
        
        validate(10);
    }
}
