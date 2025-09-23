
import java.util.*;

class Point{
  private  double x;
  private  double y;
  public Point(double x,double y){
    this.x=x;
    this.y=y;
  }
  public static  double display(Point A,Point B){
    return (Math.sqrt(Math.pow(A.x-B.x, 2)+Math.pow(A.y-B.y, 2)));
  }
}

public class J04001_khaiBaoLopPoint {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int t=sc.nextInt();
    while(t-->0){
      Point A = new Point(sc.nextDouble(), sc.nextDouble());
      Point B = new Point(sc.nextDouble(), sc.nextDouble());
      System.out.printf("%.4f\n",Point.display(A,B));
    }
  }
}
