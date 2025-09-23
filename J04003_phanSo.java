
import java.util.Scanner;


class PS{
  private long tu;
  private long mau;
  public PS(long tu,long mau){
    this.tu=tu;
    this.mau=mau;
  }
  public static long gcd(long x,long y){
    if(y==0) return x;
    return gcd(y,x%y);
  }
  public static void res(PS a) {
    long c = gcd(a.tu, a.mau);
    a.tu /= c;
    a.mau /= c;
    System.out.println(a.tu + "/" + a.mau);
  }
}
public class J04003_phanSo {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    long tu=sc.nextLong();
    long mau=sc.nextLong();
    PS phanso = new PS(tu,mau);
    PS.res(phanso);
  }
}
