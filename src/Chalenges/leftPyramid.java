package Chalenges;

public class leftPyramid {
    public static void main(String[] args) {
        int i, j, k;
        int n = 5;
        //left pyramid
//        for(i=0;i<n;i++){
//            for(j=0;j<i;j++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }

        //left upward pyramid
//        for(i=0;i<n;i++)
//        {
//            for(j=n;j>i;j--){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }


        // right pyramid
        for(i=1;i<=n;i++)
        {
            for(j=1;j<=n-i;j++)
            {
                System.out.print(" ");
            }
            for(k=1;k<=i;k++)
            {
                System.out.print("*");
        }
            System.out.println();
    }
}}
