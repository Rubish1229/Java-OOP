package Chalenges;

import java.util.Scanner;

//prorgam to create number of occurences in an array
public class NumOfOccirrencesinAray {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int arr[]=new int[5];
    int count=0;
    for(int i=0;i<5;i++)
    {
        System.out.println("Enter elements in an array : ");
        arr[i]=sc.nextInt();
    }

        System.out.println("Enter to search : ");
        int elment= sc.nextInt();
        for(int i=0;i<5;i++){
            if(elment==arr[i]){
                count++;
            }

    }
        System.out.println("Occurrence is  : "+count);


    }
}
