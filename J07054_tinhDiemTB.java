
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class SV implements Comparable<SV>{
  private String name;
  private int id;
  private double p1;
  private double p2;
  private double p3;
  public double point;
  public String ma;
  public SV(int id,String name,double p1,double p2,double p3){
    this.id=id;
    this.name=CH(name);
    this.p1=p1;
    this.p2=p2;
    this.p3=p3;
    point=(p1*3+p2*3+p3*2)/8.0;
    this.ma = (id<10) ? "SV0"+id : "SV"+id;
  }
  public static String CH(String s){
    String arr[]=s.trim().toLowerCase().split("\\s+");
    String res="";
    for(int i=0;i<arr.length;i++){
      res+=String.valueOf(arr[i].charAt(0)).toUpperCase()+arr[i].substring(1)+" ";
    }
    return res.trim();
  }
  public void display(){
    System.out.printf("%s %s %.2f ",ma,name,point);
  }
  @Override
  public int compareTo(SV other){
    if(this.point<other.point){
      return 1;
    }
    else if(this.point>other.point)
      return -1;
    return  this.ma.compareTo(other.ma);
  }
}
public class J07054_tinhDiemTB {
  public static void main(String[] args) throws IOException{
    Scanner sc=new Scanner(new File("BANGDIEM.in"));
    int n=Integer.parseInt(sc.nextLine());
    ArrayList<SV> arr=new ArrayList<>();
    for(int i=1;i<=n;i++){
      SV sv=new SV(i, sc.nextLine(), Double.parseDouble(sc.nextLine()), Double.parseDouble(sc.nextLine()), Double.parseDouble(sc.nextLine()));
      arr.add(sv);
    }
    int rank=1;
    int cnt=0;
    Collections.sort(arr);
    double cur_p=arr.get(0).point;
    for(SV x:arr){
      x.display();
      if (Math.abs(x.point - cur_p) < 1e-9){
        System.out.println(rank);
        cnt++;
      }
      else{
        rank+=cnt;
        System.out.println(rank);
        cur_p=x.point;
        cnt=1;
      }
    }
  }
}
