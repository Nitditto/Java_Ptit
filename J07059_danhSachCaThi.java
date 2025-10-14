
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

class CATHI{
  private int id;
  private String date;
  private String hour;
  private String room;
  public String ma;
  public String time;
  // public long order;
  public LocalDateTime dateTime;
  public CATHI(int id,String date,String hour,String room){
    this.id=id;
    this.date=date;
    this.hour=hour;
    this.room=room;
    this.time=date+" "+hour;
    this.ma=String.format("C%03d", id);
    DateTimeFormatter dtf=DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    // LocalDateTime dateTime=LocalDateTime.parse(time,dtf);
    // LocalDateTime dnow=LocalDateTime.now();
    // order=ChronoUnit.DAYS.between(dateTime, dnow);
    this.dateTime=LocalDateTime.parse(this.time,dtf);
  }
  public void display(){
    System.out.println(ma+" "+time+" "+room);
  }
}
public class J07059_danhSachCaThi {
  public static void main(String[] args) throws IOException{
    Scanner sc=new Scanner(new File("CATHI.in"));
    int n=Integer.parseInt(sc.next());
    ArrayList<CATHI>arr=new ArrayList<>();
    for(int i=1;i<=n;i++){
      CATHI cthi=new CATHI(i, sc.next(), sc.next(), sc.next());
      arr.add(cthi);
    }
    Collections.sort(arr,new Comparator<CATHI>(){
      public int compare(CATHI a,CATHI b){
        if(!a.dateTime.equals(b.dateTime)) return a.dateTime.compareTo(b.dateTime);
        return a.ma.compareTo(b.ma);
      }
    });
    for(CATHI x:arr){
      x.display();
    }
  }
}
