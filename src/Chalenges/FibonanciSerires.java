package Chalenges;


public class FibonanciSerires {
    public static int funFibo(int num)
    {
        if(num==0){
            return 0;
        }
        else if(num==1){
            return 1;
        }else{
            return funFibo(num-1)+funFibo(num-2);
        }
    }
    public static void main(String[] args) {
        int result=funFibo(5);
        System.out.println(result);
    }
}
