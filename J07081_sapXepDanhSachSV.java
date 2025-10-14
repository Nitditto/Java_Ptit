
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;
class SV{
  public String msv;
  public String name;
  private String phone;
  private String email;
  public String ten;
  public String ho;
  public String dem;
  public SV(String msv,String name,String phone,String email){
    this.msv=msv;
    this.name=name;
    this.phone=phone;
    this.email=email;
    String arr[]=name.split("\\s+");
    this.ten=arr[arr.length-1];
    for(int i=1;i<arr.length-1;i++){
      this.dem+=arr[i]+" ";
    }
    this.ho=arr[0];
  }
  public void display(){
    System.out.println(msv+" "+name+" "+phone+" "+email);
  }
}
public class J07081_sapXepDanhSachSV {
  public static void main(String[] args) throws IOException{
    Scanner sc=new Scanner(new File("SINHVIEN.in"));
    int n=Integer.parseInt(sc.nextLine());
    ArrayList<SV> arr=new ArrayList<>();
    while(n-->0){
      arr.add(new SV(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine()));
    }
    Collections.sort(arr,new Comparator<SV>(){
      public int compare(SV a,SV b){
        if(!a.ten.equals(b.ten)) return a.ten.compareTo(b.ten);
        else if(!a.ho.equals(b.ho)) return a.ho.compareTo(b.ho);
        else if(!a.dem.equals(b.dem)) return a.dem.compareTo(b.dem);
        return a.msv.compareTo(b.msv);
      }
    });
    for(SV x:arr){
      x.display();
    }
  }
}
