import java.util.ArrayList;
import java.util.Scanner;

public class J01006 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t=sc.nextInt();
    while (t-->0) {
      int n=sc.nextInt();
      ArrayList<Long> f=new ArrayList<Long>();
      f.add(0L);
      f.add(1L);
      f.add(1L);
      for (int i = 3; i <= 92; i++) {
        f.add(f.get(i-1)+f.get(i-2));
      }
      System.out.println(f.get(n));
    }
  }
}
