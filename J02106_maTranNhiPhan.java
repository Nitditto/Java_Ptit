
import java.util.Scanner;

public class J02106_maTranNhiPhan {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n=sc.nextInt();
    int cnt=0;
    for(int i=0;i<n;i++){
      int sum=0;
      for(int j=0;j<3;j++){
        int x=sc.nextInt();
        if(x==1) sum+=1;
      }
      if(sum>=2) cnt+=1;
    }
    System.out.println(cnt);
  }
}
