
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

class TIME{
  public String name;
  private String date1, time1;
  private String date2, time2;
  public long cnt;
  public TIME(String name,String date1,String time1,String date2,String time2){
    this.name=name;
    this.date1=date1;
    this.time1=time1;
    this.date2=date2;
    this.time2=time2;
    DateTimeFormatter dtf1=DateTimeFormatter.ofPattern("dd/MM/yyyy");
    LocalDate nIn=LocalDate.parse(date1,dtf1);
    LocalDate nOut=LocalDate.parse(date2,dtf1);
    DateTimeFormatter dtf2=DateTimeFormatter.ofPattern("HH:mm:ss");
    LocalTime tIn=LocalTime.parse(time1,dtf2);
    LocalTime tOut=LocalTime.parse(time2,dtf2);
    LocalDateTime st=LocalDateTime.of(nIn, tIn);
    LocalDateTime end=LocalDateTime.of(nOut, tOut);
    this.cnt=ChronoUnit.MINUTES.between(st, end);
  }
  public void display(){
    System.out.println(name+" "+cnt);
  }
}
public class J07084_thoiGianOnlineLienTuc {
  public static void main(String[] args) throws  IOException{
    Scanner sc=new Scanner(new File("ONLINE.in"));
    ArrayList<TIME> arr=new ArrayList<>();
    int n=Integer.parseInt(sc.nextLine());
    while(n-->0){
      String name=sc.nextLine();
      String s1[]=sc.nextLine().split("\\s+");
      String s2[]=sc.nextLine().split("\\s+");
      String date1=s1[0], time1=s1[1];
      String date2=s2[0], time2=s2[1];
      arr.add(new TIME(name, date1, time1, date2, time2));
    }
    Collections.sort(arr,new Comparator<TIME>(){
      public int compare(TIME a,TIME b){
        if(a.cnt!=b.cnt) return Long.compare(b.cnt, a.cnt);
        return a.name.compareTo(b.name);
      }
    });
    for(TIME x:arr){
      x.display();
    }
  }
}
