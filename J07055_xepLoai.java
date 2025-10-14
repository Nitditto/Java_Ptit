
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class SV{
  private int id;
  private String name;
  private double p1;
  private double p2;
  private double p3;
  public  double point;
  private String ma;
  private String rank;
  public SV(int id,String name,double p1,double p2,double p3){
    this.id=id;
    this.name=CH(name);
    this.p1=p1;
    this.p2=p2;
    this.p3=p3;
    this.ma=(id<10) ? "SV0"+id : "SV"+id;
    point=(p1*0.25+p2*0.35+p3*0.4);
    if(point>=8) rank="GIOI";
    else if(point>=6.5) rank="KHA";
    else if(point>=5) rank="TRUNG BINH";
    else rank="KEM";
  }
  public static String CH(String s){
    String arr[]=s.toLowerCase().trim().split("\\s+");
    String res="";
    for(int i=0;i<arr.length;i++){
      res+=String.valueOf(arr[i].charAt(0)).toUpperCase()+arr[i].substring(1)+" ";
    }
    return res.trim();
  }
  public void display(){
    System.out.printf("%s %s %.2f %s\n",ma,name,point,rank);
  }
}
public class J07055_xepLoai {
  public static void main(String[] args) throws IOException{
    Scanner sc=new Scanner(new File("BANGDIEM.in"));
    int n=Integer.parseInt(sc.nextLine());
    ArrayList<SV> arr=new ArrayList<>();
    for(int i=1;i<=n;i++){
      SV sv=new SV(i, sc.nextLine(), Double.parseDouble(sc.nextLine()), Double.parseDouble(sc.nextLine()), Double.parseDouble(sc.nextLine()));
      arr.add(sv);
    }
    Collections.sort(arr,(a,b)->Double.compare(b.point, a.point));
    for(SV x:arr){
      x.display();
    }
  }
}
