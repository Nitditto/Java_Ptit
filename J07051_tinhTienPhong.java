
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class customer{
  private String name;
  private String n_room;
  private String dayIn;
  private String dayOut;
  public long money;
  private int id;
  public long cnt;
  public customer(int id,String name,String n_room,String dayIn,String dayOut,long money){
    this.id=id;
    this.name=CH(name);
    this.n_room=n_room;
    this.dayIn=dayIn;
    this.dayOut=dayOut;
    char x=n_room.charAt(0);
    long fee_room;
    if(x=='1') fee_room=25;
    else if(x=='2') fee_room=34;
    else if(x=='3') fee_room=50;
    else fee_room=80;
    DateTimeFormatter dtf=DateTimeFormatter.ofPattern("dd/MM/yyyy");
    LocalDate nIn=LocalDate.parse(date(dayIn),dtf);
    LocalDate nOut=LocalDate.parse(date(dayOut),dtf);
    cnt=ChronoUnit.DAYS.between(nIn, nOut)+1;
    this.money=money+cnt*fee_room;
  }
  public static String date(String s){
    s=s.trim();
    String res[]=s.split("/");
    String tmp=(res[0].length()<2) ? ("0"+res[0]) : res[0];
    tmp+="/";
    tmp+=(res[1].length()<2) ? ("0"+res[1]) : res[1];
    tmp+="/"+res[2];
    return tmp;
  }
  public static String CH(String s){
    String arr[]=s.toLowerCase().split("\\s+");
    String res="";
    for(String x:arr){
      res+=String.valueOf(x.charAt(0)).toUpperCase()+x.substring(1)+" ";
    }
    return res.trim();
  }
  public void display(){
    String ma=String.format("KH%02d", id);
    System.out.println(ma+" "+name+" "+n_room+" "+cnt+" "+money);
  }
}
public class J07051_tinhTienPhong {
  public static void main(String[] args) throws IOException{
    Scanner sc=new Scanner(new File("KHACHHANG.in"));
    int n=Integer.parseInt(sc.nextLine());
    ArrayList<customer> arr=new ArrayList<>();
    for(int i=1;i<=n;i++){
      customer CUS=new customer(i, sc.nextLine().trim(), sc.nextLine().trim(), sc.nextLine().trim(), sc.nextLine().trim(), Long.parseLong(sc.nextLine()));
      arr.add(CUS);
    }
    Collections.sort(arr,(a,b)->Long.compare(b.money, a.money));
    for(customer x:arr){
      x.display();
    }
  }
}
