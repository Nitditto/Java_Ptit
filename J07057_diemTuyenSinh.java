
import java.io.File;
import java.io.IOException;
import java.util.*;


class TS{
  private String name;
  private int id;
  public String msv;
  public double p;
  private String dt;
  private int kv;
  public String state;
  public TS(int id,String name,double p,String dt,int kv){
    this.id=id;
    this.name=CH(name);
    this.p=p;
    this.dt=dt;
    this.kv=kv;
    this.msv=(id<10) ? "TS0"+id : "TS"+id;
    compete();
  }
  public void compete(){
    if(kv==1) p+=1.5;
    else if(kv==2) p+=1;
    if(!dt.equals("Kinh")) p+=1.5;
    if(p>=20.5) state="Do";
    else state="Truot";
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
    System.out.printf("%s %s %.1f %s\n",msv,name,p,state);
  }
}
public class J07057_diemTuyenSinh {
  public static void main(String[] args) throws IOException{
    Scanner sc=new Scanner(new File("THISINH.in"));
    int n=Integer.parseInt(sc.nextLine());
    ArrayList<TS> arr=new ArrayList<>();
    for(int i=1;i<=n;i++){
      TS ts=new TS(i, sc.nextLine(), Double.parseDouble(sc.nextLine()), sc.nextLine().trim(), Integer.parseInt(sc.nextLine()));
      arr.add(ts);
    }
    Collections.sort(arr,new Comparator<TS>(){
      public int compare(TS a,TS b){
        if(a.p!=b.p) return Double.compare(b.p, a.p);
        return a.msv.compareTo(b.msv);
      }
    });
    for(TS x:arr){
      x.display();
    }
  }
}
