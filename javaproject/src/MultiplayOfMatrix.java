import java.util.Scanner;
public class MultiplayOfMatrix{
    static int[][] multiplay(int arr1[][],int r1,int c1,int arr2[][],int r2,int c2){
         if(c1!=r2){
            System.out.println("Not possible to multiplay of these matrixes !");
            return null;
         }
         int ans[][]=new int[r1][c2];
         for(int i=0;i<r1;i++){
            for(int j=0;j<c2;j++){
                for(int k=0;k<c1;k++){
                    ans[i][j]+=arr1[i][k]*arr2[k][j];
                }
            }
         }
         return ans;
    }
    public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
     System.out.println("Enter number of row for first matrix: ");
     int r1=sc.nextInt();
     System.out.println("Enter number of column for first matrix: ");
     int c1=sc.nextInt();

     int arr1[][]=new int[r1][c1];
   System.out.println("Enter "+r1*c1+" element for first matrix: ");
     for(int i=0;i<r1;i++){
        for(int j=0;j<c1;j++){
          arr1[i][j]=sc.nextInt();
        }
        System.out.println();
     }

     System.out.println("Enter number of row for second matrix: ");
     int r2=sc.nextInt();
     System.out.println("Enter number of column for second matrix: ");
     int c2=sc.nextInt();

     int arr2[][]=new int[r2][c2];
   System.out.println("Enter "+r2*c2+" element for first matrix: ");
     for(int i=0;i<r2;i++){
        for(int j=0;j<c2;j++){
          arr2[i][j]=sc.nextInt();
        }
        System.out.println();
     }
     int ans[][]=multiplay(arr1,r1,c1,arr2,r2,c2);
     for(int i=0;i<r1;i++){
        for(int j=0;j<c2;j++){
            System.out.print(ans[i][j]+" ");
        }
        System.out.println();
     }
    }
}