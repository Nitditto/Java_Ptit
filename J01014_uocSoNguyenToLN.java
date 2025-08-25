import java.util.Scanner;

public class J01014_uocSoNguyenToLN {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int t=sc.nextInt();
    while (t-->0) {
      long n=sc.nextLong();
      for(int i=2;i<=Math.sqrt(n);i++){
        if(n%i==0){
          while (n%i==0) {
            n/=i;
          }
        }
      }
      System.out.println(n);
    }
  }
}
