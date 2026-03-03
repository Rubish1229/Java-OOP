package Chalenges;

import java.util.Scanner;

//WAP to find sum of two diagnol elements in an array in 2d arrray
public class TwoDarrrayDiagnolSUm {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter rows : ");
        int row= sc.nextInt();
        System.out.println("Enter col : ");
        int col= sc.nextInt();
        int arr[][]=new int[row][col];
        System.out.println("Enter elements : ");
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                arr[i][j]= sc.nextInt();
            }
        }

    }
}

