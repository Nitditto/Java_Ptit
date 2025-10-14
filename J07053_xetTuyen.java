
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

class SV{
  private String name;
  private int id;
  public String year;
  private double p1;
  private double p2;
  public String state;
  public long age;
  public SV(int id,String name,String year,double p1,double p2){
    this.id=id;
    this.name=CH(name);
    this.year=date(year);
    this.p1=p1;
    this.p2=p2;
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
    String res[]=s.trim().toLowerCase().split("\\s+");
    String tmp="";
    for(int i=0;i<res.length;i++){
      tmp+=String.valueOf(res[i].charAt(0)).toUpperCase()+res[i].substring(1)+" ";
    }
    return tmp.trim();
  }
  public static int calculate_age(String year){
    return 2021 - LocalDate.parse(year, DateTimeFormatter.ofPattern("dd/MM/yyyy")).getYear();
  }
  public void display(){
    String ma = id < 10 ? "PH0" + id : "PH" + id;
    double avg = (p1 + p2) / 2;
    double bonus = 0;
    if (p1 >= 8 && p2 >= 8) bonus = 1;
    else if (p1 >= 7.5 && p2 >= 7.5) bonus = 0.5;
    double total = avg + bonus;
    if (total > 10) total = 10;
    long point = Math.round(total);

    if (point >= 9) state = "Xuat sac";
    else if (point >= 8) state = "Gioi";
    else if (point >= 7) state = "Kha";
    else if (point >= 5) state = "Trung binh";
    else state = "Truot";

    int tuoi = 2021 - LocalDate.parse(year, DateTimeFormatter.ofPattern("dd/MM/yyyy")).getYear();
    System.out.printf("%s %s %d %d %s\n", ma, name, tuoi, point, state);
  }
}
public class J07053_xetTuyen {
  public static void main(String[] args) throws IOException{
    Scanner sc=new Scanner(new File("XETTUYEN.in"));
    int n=Integer.parseInt(sc.nextLine());
    ArrayList<SV>arr=new ArrayList<>();
    for(int i=1;i<=n;i++){
      SV sv=new SV(i, sc.nextLine(), sc.nextLine(), Double.parseDouble(sc.nextLine()), Double.parseDouble(sc.nextLine()));
      arr.add(sv);
    }
    for(SV x:arr){
      x.display();
    }
  }
}
