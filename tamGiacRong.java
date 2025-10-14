import java.util.Scanner;

public class tamGiacRong {
  public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();
      // int kt1=n-1;
      // for(int i=0;i<kt1;i++){
      //   System.out.print(" ");
      // }
      // System.out.println("*");

      for(int i=1;i<=n;i++){
        int skt=n-i;
        for(int j=0;j<skt;j++){
          System.out.print(" ");
        }
        if(i==1){
          System.out.println("*");
        }
        else if(i>1){
          int kt_remain=n-skt;
          String tmp="";
          for(int x=0;x<kt_remain;x++){
            tmp+=" ";
          }
          System.out.println("*"+tmp+"*");
        }
        if(i==n){
          for(int k=1;k<=n+i-1;k++){
            System.out.print("*");
          }
        }
      }
  }
}
