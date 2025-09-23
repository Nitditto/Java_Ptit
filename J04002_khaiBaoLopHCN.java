
import java.util.Scanner;
class Rectange{
  private double x;
  private double y;
  public Rectange(double x,double y){
    this.x=x;
    this.y=y;
  }
  public static void DT(double x,double y){
    System.out.printf("%.0f",x*y);
  }
  public static void CV(double x,double y){
    System.out.printf("%.0f",(x+y)*2);
  }
}
public class J04002_khaiBaoLopHCN {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    double x=sc.nextDouble();
    double y=sc.nextDouble();
    Rectange hcn = new Rectange(x, y);
    String color=sc.next().toLowerCase();
    color=String.valueOf(color.charAt(0)).toUpperCase()+color.substring(1);
    if(x<=0 || y<=0) System.out.println("INVALID");
    else{
      Rectange.CV(x, y); System.out.print(" ");
      Rectange.DT(x, y); System.out.print(" ");
      System.out.println(color);
    }
  }
}
