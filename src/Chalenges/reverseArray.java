package Chalenges;

import java.util.Arrays;

public class reverseArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println("ORIGINAL ARRAY :");
        for (int num : arr) {
            System.out.print(num);
        }
        System.out.println();

        System.out.println("REVERSED ARRAY : ");
        for(int i=0;i<arr.length/2;i++){
            int temp=arr[i];
            arr[i]=arr[arr.length-1-i];
            arr[arr.length-1-i]=temp;

        }

        for(int num:arr){
            System.out.print(num+" ");
        }

    }
}
