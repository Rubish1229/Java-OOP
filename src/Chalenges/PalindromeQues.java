package Chalenges;

import java.util.Scanner;

public class PalindromeQues {
    public static boolean isPalindrome(int[] arr){
        for(int i=0;i<=arr.length/2;i++)
        {
            if(arr[i]!=arr[arr.length-1-i]){
                return false;
            }
        }

        return true;

    }
    public static void main(String[] args) {

        //in case of integer
//        int pal=0;
//        Scanner sc=new Scanner(System.in);
//        System.out.println("Enter a number : ");
//        int original=sc.nextInt();
//        int num=original;
//
//        while(num!=0){
//            int digit=num%10;
//            pal=pal*10+digit;
//            num=num/10;
//        }
//
//        if(pal==original){
//            System.out.println("Palindrome number");
//        }
//        else{
//            System.out.println("Not a palindorme");
//        }
//    }


//incase of STRING
//Scanner sc=new Scanner(System.in);
//        System.out.println("Enter a STRING : ");
//        String original=sc.nextLine();
//        String reverse="";
//        for(int i=original.length()-1;i>=0;i--){
//            reverse=reverse+original.charAt(i);
//        }
//        if(original.equals(reverse)){
//            //if(original.equalsIgnorecase(reverse))
//            System.out.println("Palindrome");
//        }
//        else{
//            System.out.println("NOT Palindrome !!!");
//        }


        //INCAS of array
    Scanner sc=new Scanner(System.in);
        int[] arr=new int[5];
        System.out.println("Enter elements ion an array : ");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        boolean pal=isPalindrome(arr);
        if(pal){
            System.out.println("palindrome numner!!");
        }
        else{
            System.out.println("nooo not  aplaindrome!");
        }


    }
}
