package Classwork;

public class FibonanciSerires {
    public static int fibo(int n){
        int fibo;
        if(n==0){
            return 0;
        }
        else if(n==1)
        {
            return 1;
        }
        else{
            return fibo(n-1)+fibo(n-2);
        }
    }
    public static void main(String[] args) {
        System.out.println(fibo(5));

    }
}
