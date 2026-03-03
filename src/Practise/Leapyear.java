package Practise;
import java.util.*;
class function{
    public boolean isLeapYear(int y){
        if(y%400==0 || y%4==0 && y%100!=0){
            return true;
        }
        else{
            return false;
        }
    }
}
public class Leapyear {
    public static void main(String[] args) {
    function f=new function();
    Scanner sc=new Scanner(System.in);
        System.out.println("enter year:");
        int year=sc.nextInt();
    if(f.isLeapYear(year)){
        System.out.println("leap year!!!");
    }
    else{
        System.out.println("Not a leap ytear!!!");
    }
    }
}
