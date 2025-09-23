import java.util.Scanner;

class NV{
  public String mnv = "00001";
  private String name;
  private String gender;
  private String date;
  private String address;
  private String mst;
  private String day;
  public NV(String name,String gender,String date,String address,String mst,String day){
    this.name=name;
    this.gender=gender;
    this.date=date;
    this.address=address;
    this.mst=mst;
    this.day=day;
    
  }
  public void display(){
    System.out.println(mnv+" "+ name+" "+gender+" "+date+" "+address+" "+mst+" "+day);
  }
}
public class J04007_khaiBaoLopSinhVien {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    NV emp=new NV(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine(),sc.nextLine());
    emp.display();
  }
}
