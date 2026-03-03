package Classwork;

public class Matrix {
    public static void main(String[] args) {
        int [][]matrixA={{2,4},{6,8}};
        int [][]matrixB={{1,3},{5,7}};
        int [][]sum=new int[2][2];
        int i,j;
        for(i=0;i<2;i++){
            for(j=0;j<2;j++)
            {
                sum[i][j]=matrixA[i][j]+matrixB[i][j];
            }
        }


        //prnting
        for(i=0;i<2;i++)
        {
            for(j=0;j<2;j++){
                System.out.print(sum[i][j]+" ");
            }
            System.out.println(" ");
        }

    }
}
