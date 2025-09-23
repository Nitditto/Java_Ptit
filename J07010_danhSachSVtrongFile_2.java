
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

class SV{
  private int id;
  private String name;
  private String lop;
  private String date;
  private double point;
  public String ma;
  public SV(int id,String name, String lop, String date, double point){
    this.id=id;
    this.name=name;
    this.lop=lop;
    this.date=date;
    this.point=point;
  }
  public void display(){
    String arr[]=date.split("/");
    String res="";
    if(arr[0].length()<2) res="0"+arr[0];
    else res=arr[0];
    res+="/";
    if(arr[1].length()<2) res=res+"0"+arr[1];
    else res+=arr[1];
    res+="/";
    res+=arr[2];
    ma="B20DCCN0";
    if(id<10) ma+="0"+String.valueOf(id);
    else ma+=String.valueOf(id);
    System.out.printf("%s %s %s %s %.2f",ma,name,lop,res,point);
  }
}
public class J07010_danhSachSVtrongFile_2 {
  public static void main(String[] args) throws FileNotFoundException{
    Scanner sc=new Scanner(new File("SV.in"));
    int n=Integer.parseInt(sc.nextLine());
    for(int i=1;i<=n;i++){
      SV stud=new SV(i,sc.nextLine(),sc.nextLine(),sc.nextLine(),Double.parseDouble(sc.nextLine()));
      stud.display();
      System.out.println();
    }
  }
}
