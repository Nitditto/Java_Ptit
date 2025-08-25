import java.math.BigInteger;
import java.util.Scanner;

public class J01021_tinhLuyThua {
  static Long mod=1000000007L;
  public static Long pow(Long n,Long k){
    if(k==0) return 1L;
    Long x = pow(n,k/2);
    x=(x*x)%mod;
    if(k%2==0) return x;
    return (x*n)%mod;
  }
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    while (true) {
      Long a=sc.nextLong();
      Long b=sc.nextLong();
      if(a==b && a==0) break;
      System.out.println(pow(a, b)); 
    }
  }
}
