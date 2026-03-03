package Practise;

class FunPalindrome{
    public void function(int n){
        int result=0,rem=0;
        int temp=n;
        while(n>0){
            rem=n%10;
            result=(result*10)+rem;
            n=n/10;
        }
        if(temp==result){
            System.out.println(temp+"is palindrome");
        }
        else{
            System.out.println(temp+"is not a palindrome");
        }
    }
}
public class Palindrome {
    public static void main(String[] args) {
        FunPalindrome p=new FunPalindrome();
        p.function(1001);
    }
}
