
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class SUB{
  private String ma;
  public String name;
  private int cnt;
  public SUB(String ma,String name,int cnt){
    this.ma=ma;
    this.name=name;
    this.cnt=cnt;
  }
  public void display(){
    System.out.println(ma+" "+name+" "+cnt);
  }
}
public class J07034_danhSachMonHoc {
  public static void main(String[] args) throws IOException{
    Scanner sc=new Scanner(new File("MONHOC.in"));
    int n=Integer.parseInt(sc.nextLine());
    ArrayList<SUB> arr=new ArrayList<>();
    for(int i=0;i<n;i++){
      SUB subj=new SUB(sc.nextLine(), sc.nextLine().trim(), Integer.parseInt(sc.nextLine()));
      arr.add(subj);
    }
    Collections.sort(arr,(a,b)->a.name.compareTo(b.name));
    for(SUB x:arr){
      x.display();
    }
  }
}
