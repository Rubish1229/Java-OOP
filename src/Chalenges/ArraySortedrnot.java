package Chalenges;
//program to check a given array is sorted or not
public class ArraySortedrnot {
    public static void main(String[] args) {
        int arr[]={10,2,3,4,5};
        boolean decision=true;
        for(int i=0;i<arr.length-1;i++)
        {

                if(arr[i]>arr[i+1]){
                    decision=false;
                    break;

            }
        }
        if(decision){
            System.out.println("sorted");
        }
        else{
            System.out.println("not  sorted!!");
        }

    }
}
