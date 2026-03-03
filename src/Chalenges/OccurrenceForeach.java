package Chalenges;
//wap to find occurrencese od elamenrt using for each loop in array
public class OccurrenceForeach {
    public static void main(String[] args) {
        int arr[]={10,20,30,10,40};
        int search=10;
        int found=0;
        for(int num : arr){
            if(num==search){
                found++;
            }
        }
        System.out.println("element : "+search+"found" +found +"times");
    }
}
