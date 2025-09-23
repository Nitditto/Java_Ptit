
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class DN{
  public String ma;
  private String name;
  private String cnt;
  public DN(String ma,String name,String cnt){
    this.ma=ma;
    this.name=name;
    this.cnt=cnt;
  }
  public void display(){
    System.out.println(ma+" "+name+" "+cnt);
  }
}
public class J07037_danhSachDoanhNghiep {
  public static void main(String[] args) throws IOException{
    Scanner sc=new Scanner(new File("DN.in"));
    ArrayList<DN> arr=new ArrayList<>();
    int n=Integer.parseInt(sc.nextLine());
    for(int i=0;i<n;i++){
      DN dn=new DN(sc.nextLine(), sc.nextLine().trim(), sc.nextLine());
      arr.add(dn);
    }
    Collections.sort(arr,(a,b)->a.ma.compareTo(b.ma));
    for(DN x:arr){
      x.display();
    }
  }
}
