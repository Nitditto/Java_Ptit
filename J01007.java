import java.util.ArrayList;
import java.util.Scanner;

public class J01007 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    ArrayList<Long> f=new ArrayList<Long>();
    f.add(0L);
    f.add(1L);
    f.add(1L);
    for (int i = 3; i <= 92; i++) {
      f.add(f.get(i-1)+f.get(i-2));
    }
    int t=sc.nextInt();
    while (t-->0) {
      Boolean ok=false;
      Long n=sc.nextLong();
      for(int i=0;i<=92;i++){
        if (f.get(i).equals(n)){
          System.out.println("YES");
          ok=true;
          break;
        }
      }
      if(!ok) System.out.println("NO");
    }
  }
}
