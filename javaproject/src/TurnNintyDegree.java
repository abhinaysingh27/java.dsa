import java.util.Scanner;
public class TurnNintyDegree{

    static void swap(int arr[][],int i,int j){
        int temp=arr[i][j];
        arr[i][j]=arr[j][i];
        arr[j][i]=temp;
    }

    static void reverseRow(int arr[][],int r,int c){
        for(int i=0;i<r;i++){
            int left=0,right=c-1;
            while(left<right){
                int temp=arr[i][left];
                arr[i][left]=arr[i][right];
                arr[i][right]=temp;
                left++;
                right--;
            }
        }
    }

    static int[][] rotate(int arr[][],int r,int c){
        for(int i=0;i<r;i++){
            for(int j=i;j<c;j++){
                swap(arr,i,j);
            }
        }
        reverseRow(arr,r,c);
        return arr;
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

        rotate(matrix,r,c);

            for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
              System.out.print( matrix[i][j]+" ");
            }
            System.out.println();
        }
    }
}