package Chalenges;

import java.util.Arrays;
import java.util.Scanner;

public class DiagnolSum {
    public static long sumOfDiagnol(int arr[][])
    {
        long leftSum=sumOfleft_Diagnol(arr);
        long rightSum=sumOfRIghtDiagnol(arr);
        long total=leftSum+rightSum;
        if(arr.length%2!=0){
            int index=arr.length/2;
            total-=arr[index][index];
        }

        return total;
    }
    public static long sumOfleft_Diagnol(int arr[][])
    {
        long sum=0;
        for(int i=0;i<arr.length;i++){
            //(1,1)  (2,2)   (3,3)
                sum=sum+arr[i][i];

        }
        return sum;
    }
    public static long sumOfRIghtDiagnol(int arr[][])
    {
        long sum=0;
        for(int i=0;i<arr.length;i++){
                sum=sum+arr[i][arr.length-1-i];

        }
        return sum;
    }


    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("ENter elemeents in array: ");
        int arr[][]=new int[2][2];
        for(int i=0;i<arr.length;i++) {
            for (int j = 0; j < arr.length; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
    long result=sumOfDiagnol(arr);
//
//
        System.out.println("usinf deep to method : "+ Arrays.deepToString(arr));
        System.out.println("ANSWER : "+result);

    }
}
