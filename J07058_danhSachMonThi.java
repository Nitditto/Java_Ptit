
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

class MH{
  public  String ma;
  private String name;
  private String ht;
  public MH(String ma,String name,String ht){
    this.ma=ma;
    this.name=name;
    this.ht=ht;
  }
  public void display(){
    System.out.println(ma+" "+name+" "+ht);
  }
}
public class J07058_danhSachMonThi {
  public static void main(String[] args) throws IOException{
    Scanner sc=new Scanner(new File("MONHOC.in"));
    int n=Integer.parseInt(sc.nextLine());
    ArrayList<MH> arr=new ArrayList<>();
    for(int i=0;i<n;i++){
      MH sub=new MH(sc.nextLine(), sc.nextLine(), sc.nextLine());
      arr.add(sub);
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
