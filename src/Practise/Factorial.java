package Practise;

 class Factt{
    public int fact(int n){
        if(n==0){
            return 1;
        }
        else {
            return n*fact(n-1);
        }
    }
}
public class Factorial {

    public static void main(String[] args) {
        int num;
        Factt f=new Factt();
        System.out.println(f.fact(5));

    }
}
