package Sorting;


public class BubbleSort {
    public static void display(int arr[])
    {
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i]);
        }
    }
    public static void main(String[] args) {
        int arr[]={7,9,4,8,2,1};
        int i,j;
        for(i=0;i<arr.length-1;i++){
            for(j=0;j<arr.length-1-i;j++)
            {
                if(arr[j]>arr[j+1]){
                //swapping the value
                int temp=arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=temp;
            }
        }
    }
display(arr);
}
}
