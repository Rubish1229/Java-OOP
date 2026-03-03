package Chalenges;

public class StringMerge {
    public static int[] merge(int arr1[],int arr2[]){
    int newSize=arr1.length+arr2.length;
    int[] newArr=new int[newSize];
    int i=0,j=0,k=0;
    while(i< arr1.length||j<arr2.length){
        if(((i<arr1.length)&&(arr1[i]<arr2[j]))||j==arr2.length ){
            newArr[k]=arr1[i];
            i++;
            k++;
        }else{
            newArr[k]=arr2[j];
            k++;
            j++;
        }
    }
    return newArr;
    }
    public static void main(String[] args) {
        int i=0;
        int arr1[]={1,3,5,7,90};
        int arr2[]={2,4,6,8,100};
        int mergeArr[]=merge(arr1,arr2);
        while( i<mergeArr.length){
            System.out.println(mergeArr[i]);
            i++;

        }

    }
}
