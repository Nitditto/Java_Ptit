
import java.util.Scanner;

class SV{
  public String msv="B20DCCN001";
  private String name;
  private String lop;
  private String date;
  private double point;
  public SV(String name,String lop,String date,double point){
    this.name=name;
    this.lop=lop;
    this.date=date;
    this.point=point;
  }
  public void display(){
    String arr[] = date.split("/");
    if(arr[0].length()<2){
      arr[0]="0"+arr[0];
    }
    if(arr[1].length()<2){
      arr[1]="0"+arr[1];
    }
    System.out.print(msv+" "+name+" "+lop+" "+arr[0]+"/"+arr[1]+"/"+arr[2]+" ");
    System.out.printf("%.2f",point);
  }
}

public class J04006_khaiBaoLopSV {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    SV stu=new SV(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextDouble());
    stu.display();
  }
}
