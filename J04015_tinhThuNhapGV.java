
import java.util.Scanner;

class GV{
  private String ma;
  private String name;
  private int salary;
  public GV(String ma,String name,int salary){
    this.ma=ma;
    this.name=name;
    this.salary=salary;
  }
  public void display(){
    int ma_gach=Integer.valueOf(ma.substring(ma.length()-2));
    String cv=ma.substring(0,2);
    int phu_cap;
    if(cv.equals("HT")){
      phu_cap=2000000;
    }
    else if(cv.equals("HP")){
      phu_cap=900000;
    }
    else{
      phu_cap=500000;
    }
    System.out.println(ma+" "+name+" "+ma_gach+" "+phu_cap+" "+(ma_gach*salary+phu_cap));
  }
}
public class J04015_tinhThuNhapGV {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    GV teacher=new GV(sc.nextLine(), sc.nextLine(), sc.nextInt());
    teacher.display();
  }
}
