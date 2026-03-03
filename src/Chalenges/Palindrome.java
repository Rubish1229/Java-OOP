package Chalenges;

public class Palindrome {
    public static void funPalindrome(int num){
        int org=num;
        int pal=0,digit;

while(num>0) {
    digit = num % 10;
    pal = (pal * 10) + digit;
    num = num / 10;
}
if(org==pal)
{
    System.out.println("Paalindrome number");
}
else{
    System.out.println("Not a palindrome number !!!");
}
    }
    public static void main(String[] args) {
        //121
        funPalindrome(121);

    }
}
