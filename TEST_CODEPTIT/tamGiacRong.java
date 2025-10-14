
import java.util.Scanner;

public class tamGiacRong {
  public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();
      int p=1;
      for(int i=1;i<=n;i++){
        for(int j=1;j<=n-i;j++){
          System.out.print(" ");
        }
        if(i==n){
          for(int x=1;x<=n+n-1;x++){
            System.out.print("*");
          }
        }
        else if(i==1){
          System.out.println("*");
        }
        else if(i>1){
          System.out.print("*");
          int skt_mid=p;
          for(int x=0;x<p;x++){
            System.out.print(" ");
          }
          p+=2;
          System.out.println("*");
        }
      }
  }
}



// ____* 
// ___*_* 
// __*___*
// _*_____*
// *********
