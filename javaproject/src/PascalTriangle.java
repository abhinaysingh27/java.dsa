import java.util.Scanner;
public class PascalTriangle{
    static int[][] pascal(int r){

        int matrix[][]=new int[r][];
        for(int i=0;i<r;i++){
          matrix[i]=new int[i+1];
          matrix[i][0]=matrix[i][i]=1;
          for(int j=1;j<i;j++){
            matrix[i][j]=matrix[i-1][j-1]+matrix[i-1][j];
          }
          System.out.println();
        }
        return matrix;
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of row");
        int r=sc.nextInt();

        int ans[][]=pascal(r);

        for(int i=0;i<r;i++){
            for(int j=0;j<i+1;j++){
                System.out.print(ans[i][j]+" ");
            }
            System.out.println();
        }


    }
}