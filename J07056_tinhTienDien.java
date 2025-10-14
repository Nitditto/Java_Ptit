
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class KH{
  private String name;
  private String type;
  private long head;
  private long last;
  private int id;
  public String ma;
  public long res1,res2,vat,total;
  public KH(int id,String name,String type,long head,long last){
    this.id=id;
    this.name=CH(name);
    this.type=type;
    this.head=head;
    this.last=last;
    this.ma=(id<10) ? "KH0"+id : "KH"+id;
    compute();
  }
  public static String CH(String s){
    String arr[]=s.toLowerCase().trim().split("\\s+");
    String res="";
    for(int i=0;i<arr.length;i++){
      res+=String.valueOf(arr[i].charAt(0)).toUpperCase()+arr[i].substring(1)+" ";
    }
    return res.trim();
  }
  private void compute(){
    long dm;
    if(type.equals("A")) dm=100;
    else if(type.equals("B")) dm=500;
    else dm=200;
    long sd=last-head;
    if(sd<=dm){
        res1=sd*450;
        res2=0;
    } else {
        res1=dm*450;
        res2=(sd-dm)*1000;
    }
    vat=res2*5/100;
    total=res1+res2+vat;
  }
  public void display(){
    System.out.println(ma+" "+name+" "+res1+" "+res2+" "+vat+" "+total);
  }
}

public class J07056_tinhTienDien {
  public static void main(String[] args) throws IOException{
    Scanner sc=new Scanner(new File("KHACHHANG.in"));
    int n=Integer.parseInt(sc.nextLine());
    ArrayList<KH>arr=new ArrayList<>();
    for(int i=1;i<=n;i++){
      String name=sc.nextLine();
      String parts[]=sc.nextLine().trim().split("\\s+");
      String type=parts[0];
      long head=Long.parseLong(parts[1]);
      long last=Long.parseLong(parts[2]);
      KH kh=new KH(i, name, type, head, last);
      arr.add(kh);
    }
    Collections.sort(arr, (a, b) -> Long.compare(b.total, a.total));
    for (KH x : arr) {
        x.display();
    }

  }
}
