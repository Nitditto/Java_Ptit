import java.util.Scanner;

class TG{
  public double x;
  public double y;
  public TG(double x, double y){
    this.x=x;
    this.y=y;
  }
  public double distance(TG other){
    return Math.sqrt(Math.pow(this.x-other.x,2)+Math.pow(this.y-other.y,2));
  }
}
public class J04008_chuViTamGiac {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int t=sc.nextInt();
    while(t-->0){
      TG a=new TG(sc.nextDouble(), sc.nextDouble());
      TG b=new TG(sc.nextDouble(), sc.nextDouble());
      TG c=new TG(sc.nextDouble(), sc.nextDouble());
      double S = 0.5 * (Math.abs(a.x*(b.y-c.y)+b.x*(c.y-a.y)+c.x*(a.y-b.y)));
      if(S<=0){
        System.out.println("INVALID");
      }
      else{
        double ab=a.distance(b);
        double ac=a.distance(c);
        double bc=b.distance(c);
        System.out.printf("%.3f\n",ab+bc+ac);
      }
    }
  }
}
