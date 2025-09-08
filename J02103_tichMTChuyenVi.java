
import java.util.Scanner;

public class J02103_tichMTChuyenVi {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t=sc.nextInt();
    for(int i_=1;i_<=t;i_++){
      System.out.println("Test "+i_+":");
      int n=sc.nextInt();
      int m=sc.nextInt();
      int a[][]=new int[n][m];
      for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
          a[i][j]=sc.nextInt();
        }
      }
      int at[][]=new int[m][n];
      for(int i=0;i<m;i++){
        for(int j=0;j<n;j++){
          at[i][j]=a[j][i];
        }
      }
      int tich[][]=new int[n][n];
      for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
          for(int k=0;k<m;k++){
            tich[i][j]+=a[i][k]*at[k][j];
          }
        }
      }
      for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
          System.out.print(tich[i][j]+" ");
        }
        System.out.println();
      }
    }
  }
}
// 1  2  1 3
// 3  4  2 4
// 1*1+2*2=5  1*3+2*4=11
// 3*1+4*2=11 3*3+4*4=25