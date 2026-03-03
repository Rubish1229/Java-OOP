package Classwork;

public class matrixmultiplicaton {
    public static void main(String[] args) {
        int matrixA[][]={{1,3},{5,7}};
        int matrixB[][]={{2,4},{6,8}};
        int i,j,k;
        int result[][]=new int[2][2];
        for(i=0;i<2;i++){
            for(j=0;j<2;j++){
                for(k=0;k<2;k++)
                {
                  result[i][j]+=matrixA[i][k]*matrixB[k][j];
                }
            }
        }


        for(i=0;i<2;i++)
        {
            for(j=0;j<2;j++){
                System.out.print(result[i][j]+"   ");
            }
            System.out.println(" ");
        }

    }
}
