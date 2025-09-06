import java.util.Scanner;
public class Spiral{

    static int[] spiral(int matrix[][],int r,int c){
       int ans[]=new int[r*c];

       int firstRow=0,lastrow=r-1,firstColumn=0,lastColumn=c-1;
       
       int index=0;
       int totalElement=0;
       while(totalElement<(r*c)){
        //for first row
        for(int i=firstColumn;i<=lastColumn&&totalElement<r*c;i++){
            ans[index++]=matrix[firstRow][i];
            totalElement++;
        }
        firstRow++;
        //for last column
        for(int j=firstRow;j<=lastrow&&totalElement<r*c;j++){
            ans[index++]=matrix[j][lastColumn];
            totalElement++;
        }
        lastColumn--;
        //for last row;
        for(int i=lastColumn;i>=firstColumn&&totalElement<r*c;i--){
            ans[index++]=matrix[lastrow][i];
            totalElement++;
        }
        lastrow--;
        //for first column
        for(int j=lastrow;j>=firstRow&&totalElement<r*c;j--){
            ans[index++]=matrix[j][firstColumn];
            totalElement++;
        }
        firstColumn++;
    }
     return ans;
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
        int ans[]=spiral(matrix,r,c);
        for(int i=0;i<r*c;i++){
            System.out.print(ans[i]+" ");
        }
    }
}