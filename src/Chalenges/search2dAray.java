package Chalenges;

import java.util.Scanner;

public class search2dAray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter roes : ");
        int rows=sc.nextInt();
        System.out.println("Enter columns : ");
        int cols=sc.nextInt();
        int arr[][]=new int[rows][cols];

        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
               arr[i][j]=sc.nextInt();
            }
        }

        System.out.println("Arra is :");
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println("");
        }

        System.out.println("Enter the element to SEARCH : ");
        int elem=sc.nextInt();
        boolean found=false;
        for(int i=0;i<rows;i++) {
            for (int j = 0; j < cols; j++) {
                if(arr[i][j]==elem){

                    found=true;
                    break;
                }
            }
            if(found){
                System.out.println("Element found");
                break;

            }
            else{
                System.out.println("ELEMENT NOT FOUND !!!");
            }
        }
    }
}
