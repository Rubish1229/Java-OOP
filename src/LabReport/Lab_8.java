package LabReport;

import java.util.Scanner;

public class Lab_8 {
    public static void main(String[] args) {
        char  ch;
        String str;
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the alphabet for a-z and A-Z:");
        str=sc.next();
        if(str.length()!=1)
        {
            System.out.println("Choose a single alphabet");
        }
        else{
            ch=str.charAt(0);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'){
                System.out.println("Vowel");
            }
            else{
                System.out.println("Consonant");
            }

        }
    }
}
