package Classwork;

public class VariableArgs {
    public static int sum(int x,int ...arr)
    {
        int total=x;
        for(int a:arr) {
            total += a;
        }
        return total;
    }
    public static void main(String[] args) {
        System.out.println("learning variable arguments");
        System.out.println(sum(1,2,3));
        System.out.println(sum(1,2));
    }
}
