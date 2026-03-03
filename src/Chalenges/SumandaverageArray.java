package Chalenges;

import java.util.Scanner;

//wap  to do sum and average of all elements in 2d arrau
public class SumandaverageArray {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int sum=0;
        System.out.println("Enter row:");
        int row = sc.nextInt();
        System.out.println("Enter column:");
        int col = sc.nextInt();
        System.out.println("Enter elements in array :");
        int arr[][]=new int[row][col];
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                arr[i][j]=sc.nextInt();
            }

        }

        for(int i = 0; i< row; i++)
        {
            for(int j=0;j<col;j++)
            {
                sum=sum+arr[i][j];
            }
        }
        double avg=sum/(row*col);
        System.out.println("Sum is : "+sum);
        System.out.println("Average is : "+avg);



    }
}
