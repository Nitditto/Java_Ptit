
import java.util.Scanner;

public class hinhThoiRong {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int p=1;
    for(int i=1;i<=n;i++){
      for(int j=1;j<=n-i;j++){
        System.out.print(" ");
      }
      // if(i==n){
      //   int kt=n+1;
      //   String s="";
      //   for(int x=1;x<=kt;x++){
      //     s+=" ";
      //   }
      //   System.out.println("*"+s+"*");
      // }
      if(i==1){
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
    for(int i=1;i<=n-1;i++){
      for(int j=1;j<=i;j++){
        System.out.print(" ");
      }
      if(i==n-1){
        System.out.println("*");
      }
      else{
        System.out.print("*");
        p-=2;
        int skt_mid=p;
        for(int x=0;x<p-2;x++){
          System.out.print(" ");
        }
        System.out.println("*");
      }
      
    }
  }
}
