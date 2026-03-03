package Chalenges;

import java.util.Arrays;

//wap to return a new array and deleting a specific element
public class deletionOfElementInArray {
    public static int[] deleteElement(int[] arr,int elementTODelete){
        int count=0;

        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==elementTODelete){
                count++;
            }
        }
        if(count==0){
            return arr;
        }

        int newArray[]=new int[arr.length-count];
        int index=0;

        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]!=elementTODelete){
                newArray[index++]=arr[i];
            }
        }

        //for each loop
//        for(int i:arr)
//        {
//            if(i!=elementTODelete){
//                newArray[index++]=i;
//            }
//        }
        return newArray;
    }




    public static void main(String[] args) {
    int originalArray[]={10,20,30,40,50};
    int element=30;

    int[] result=deleteElement(originalArray,element);

        System.out.println("Original array : "+ Arrays.toString(originalArray));
        System.out.println("Updated array : "+Arrays.toString(result));

    }
}
