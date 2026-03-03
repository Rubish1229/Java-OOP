package Sorting;

public class SelectionSort {
    public static void main(String[] args) {
        int arr[]={8,7,5,2,1};
        int i,j;
        for(i=0;i<arr.length-1;i++)
        {
            int smallest=i;

            for(j=i+1;j<arr.length;j++)
            {
                if(arr[smallest]>arr[j]) {
                    smallest = j;
                }
                int temp=arr[smallest];
                arr[smallest]=arr[i];
                arr[i]=temp;
            }
        }
        //printing
        System.out.println("Printing reversed array:");
        for(i=0;i< arr.length;i++)
        {
            System.out.println(arr[i]);
        }
    }
}
