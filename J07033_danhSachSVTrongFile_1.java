
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class SV{
  public String msv;
  private String name;
  private String lop;
  private String email;
  public SV(String msv,String name,String lop,String email){
    this.msv=msv;
    this.name=name;
    this.lop=lop;
    this.email=email;
  }
  public void display(){
    String res[]=name.trim().split(" +");
    name="";
    for(int i=0;i<res.length;i++){
      name+=String.valueOf(res[i].charAt(0)).toUpperCase()+res[i].substring(1).toLowerCase()+" ";
    }
    System.out.println(msv+" "+name.trim()+" "+lop+" "+email);
  }
}
public class J07033_danhSachSVTrongFile_1 {
  public static void main(String[] args) throws IOException{
    Scanner sc=new Scanner(new File("SINHVIEN.in"));
    ArrayList<SV> arr1=new ArrayList<>();
    int n=Integer.parseInt(sc.nextLine());
    for(int i=0;i<n;i++){
      SV stud=new SV(sc.nextLine(), sc.nextLine().toLowerCase(), sc.nextLine(), sc.nextLine());
      arr1.add(stud);
    }
    Collections.sort(arr1, (a,b)-> a.msv.compareTo(b.msv));
    for(SV x:arr1){
      x.display();
    }
  }
}
