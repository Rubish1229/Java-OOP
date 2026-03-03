package Chalenges;

public class Fibonancii {
    public static void main(String[] args) {
        int num = 10;

        for (int i=0;i<num;i++) {
            System.out.println(fibo(i));
        }
    }
    public static int fibo(int x){
        if(x==0){
            return 0;
        }
        else if(x==1){
            return 1;
        }
        else{
            return fibo(x-1)+fibo(x-2);
        }
    }
}
