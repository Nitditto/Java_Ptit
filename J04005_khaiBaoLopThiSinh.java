
import java.util.Scanner;

class TS{
  private String name;
  private String date;
  private double p1;
  private double p2;
  private double p3;
  public TS(String name,String date,double p1,double p2,double p3){
    this.name=name;
    this.date=date;
    this.p1=p1;
    this.p2=p2;
    this.p3=p3;
  }
  public void display(){
    System.out.printf("%s %s %.1f",name,date,p1+p2+p3);
  }
}
public class J04005_khaiBaoLopThiSinh {
  public static void main(String[] args) {
    Scanner  sc =new Scanner(System.in);
    String name = sc.nextLine();
    String date = sc.nextLine();
    double p1 = sc.nextDouble();
    double p2 = sc.nextDouble();
    double p3 = sc.nextDouble();

    TS student = new TS(name, date, p1, p2, p3);
    student.display();
  }
}
