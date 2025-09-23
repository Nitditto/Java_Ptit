
import java.util.Scanner;

class PS{
  private long x;
  private long y;
  public PS(long x,long y){
    this.x=x;
    this.y=y;
  }
  public static long gcd(long x,long y){
    if(y==0) return x;
    return gcd(y,x%y);
  }
  public void rutgon(long x,long y){
    long mc=gcd(x,y);
    x/=mc;
    y/=mc;
    System.out.println(x+"/"+y);
  }
  public void tong(PS a, PS b){
    long tu=a.x*b.y+b.x*a.y;
    long mau=a.y*b.y;
    rutgon(tu, mau);
  }
}
public class J04004_tongPhanSo {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    PS a=new PS(sc.nextLong(), sc.nextLong());
    PS b=new PS(sc.nextLong(), sc.nextLong());
    PS res = new PS(0, 1);
    res.tong(a, b);
  }
}
