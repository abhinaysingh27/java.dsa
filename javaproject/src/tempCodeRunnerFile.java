          matrix[i][0]=matrix[i][i]=1;
          for(int j=1;j<i;j++){
            matrix[i][j]=matrix[i-1][j-1]+matrix[i-1][j];
          }
          System.out.println();
        }