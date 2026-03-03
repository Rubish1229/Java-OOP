package Chalenges;
//
import java.util.Scanner;
//
public class PalindromeString {
    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        System.out.println("Enter a string  : ");
//        String str=sc.next();
//        System.out.println("Your string is : "+(pal(str)?"palindrome":"not palindrome!!!"));
//    }
//
//    public static boolean pal(String s){
//        if(s.length()<=1){
//            return true;
//        }
//        if(s.charAt(0)!=s.charAt(s.length()-1)){
//            return false;
//        }
//        return pal(s.substring(1,s.length()-1));
//    }
//}

        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        System.out.println((function(name)?"palindrome ": "not palindrome"));



    }
    public static boolean function(String s){
        if(s.length()==1){
            return true;
        }
        if(s.charAt(0)!=s.length()-1){
            return false;
        }
        return function(s.substring(1,s.length()-1));
    }
}
