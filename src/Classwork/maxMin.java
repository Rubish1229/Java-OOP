package Classwork;

public class maxMin {
    public static void main(String[] args) {
        int []arr={10,30,20,105,60};
        int max=0;
        for(int i=0;i<arr.length-1;i++)
        {
            if(arr[i]>arr[i+1])
            {
                 max=arr[i];
            }
            else{
                max=arr[i+1];
            }
        }
        System.out.println("max value is : "+max);
    }
}
