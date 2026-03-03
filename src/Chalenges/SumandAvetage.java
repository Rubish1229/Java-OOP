package Chalenges;

import java.util.Scanner;

public class SumandAvetage {
    public static int sum(int arr[]){
        int result=0;
       for(int i=0;i< arr.length;i++){
            result+=arr[i];
       }
        return result;
    }

    public static int Average(int arr[]){
        int avg=0;
        for(int i=0;i<arr.length;i++)
        {
            avg=sum(arr)/5;
        }
        return avg;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=5;
        int i;
        int[] arr=new int[size];
        for(i=0;i<size;i++){
            System.out.println("enter element : ");
            arr[i]=sc.nextInt();
        }
        System.out.println("printing array : ");
        for(i=0;i<size;i++){
            System.out.println(arr[i]);
        }
        System.out.println("Su od array is : "+sum(arr));
        System.out.println("Average is:"+Average(arr));
    }
}
