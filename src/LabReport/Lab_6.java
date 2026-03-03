package LabReport;

public class Lab_6 {
    public static void main(String[] args) {
        int i;
        int evenSum=0,oddSum=0;
        for(i=0;i<=10;i++)
        {
            if(i%2==0)
            {
              evenSum=evenSum+i;
            }
            else{
                oddSum=oddSum+i;
            }
        }
        System.out.println("Sum of even num:"+evenSum);
        System.out.println("Sum of odd num:"+oddSum);
    }
}
