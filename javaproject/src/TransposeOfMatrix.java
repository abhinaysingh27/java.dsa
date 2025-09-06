import java.util.Scanner;
public class TransposeOfMatrix{

    static int[][] transpose(int matrix[][],int r,int c){
       for(int i=0;i<r;i++){
        for(int j=i;j<c;j++){
            int temp=matrix[i][j];
           matrix[i][j]=matrix[j][i];
           matrix[j][i]=temp;
        }
       }
       return matrix;
    }

    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of row for matrix: ");
        int r=sc.nextInt();

        System.out.println("Enter number of column for matrix: ");
        int c=sc.nextInt();

        int matrix[][]=new int[r][c];
       
       System.out.println("Enter "+r*c+" element for matrix: ");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                matrix[i][j]=sc.nextInt();
            }
            System.out.println();
        }
        transpose(matrix,r,c);

        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
    }
}