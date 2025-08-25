import java.util.Scanner;

public class J01009 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    Long sum=0L, tich=1L;
    for (int i = 1; i <= n; i++) {
      tich*=i;
      sum+=tich;
    }
    System.out.println(sum);
  }
}
