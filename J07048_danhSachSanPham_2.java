
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class SP implements Comparable<SP>{
  private String name;
  public String ma;
  public int mn;
  private String time;
  public SP(String ma,String name,int mn, String time){
    this.ma=ma;
    this.name=name;
    this.mn=mn;
    this.time=time;
  }
  @Override
  public String toString(){
    return ma+" "+name+" "+mn+" "+time;
  }
  @Override
  public int compareTo(SP other){
    if(this.mn!=other.mn){
      return Integer.compare(other.mn,this.mn);
    }
    return this.ma.compareTo(other.ma);
  }
}
public class J07048_danhSachSanPham_2 {
  public static void main(String[] args) throws IOException{
    Scanner sc=new Scanner(new File("SANPHAM.in"));
    int n=Integer.parseInt(sc.nextLine());
    ArrayList<SP>arr=new ArrayList<>();
    for(int i=0;i<n;i++){
      SP sp=new SP(sc.nextLine(), sc.nextLine(), Integer.parseInt(sc.nextLine()), sc.nextLine());
      arr.add(sp);
    }
    Collections.sort(arr);
    for(SP x:arr) System.out.println(x);
  }
}
