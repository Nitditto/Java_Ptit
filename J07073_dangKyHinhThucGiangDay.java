
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

class MH{
  public String ma;
  private String name;
  private int stc;
  private String lt;
  public String th;
  public MH(String ma,String name,int stc,String lt,String th){
    this.ma=ma;
    this.name=name;
    this.stc=stc;
    this.lt=lt;
    this.th=th;
  }
  public void display(){
    System.out.println(ma+" "+name+" "+stc+" "+lt+" "+th);
  }
}
public class J07073_dangKyHinhThucGiangDay {
  public static void main(String[] args) throws IOException{
    Scanner sc=new Scanner(new File("MONHOC.in"));
    int n=Integer.parseInt(sc.nextLine());
    ArrayList<MH> arr=new ArrayList<>();
    while(n-->0){
      MH mh=new MH(sc.nextLine(), sc.nextLine(), Integer.parseInt(sc.nextLine()), sc.nextLine(), sc.nextLine());
      if(!mh.th.equals("Truc tiep"))
        arr.add(mh);
    }
    Collections.sort(arr,new Comparator<MH>(){
      public int compare(MH a,MH b){
        return a.ma.compareTo(b.ma);
      }
    });
    for(MH x:arr){
      x.display();
    }
  }
}
