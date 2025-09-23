
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;

class CUS{
  private int id;
  private String name;
  private String ma;
  private String dayIn;
  private String dayOut;
  public long cnt;
  public CUS(int id,String name,String ma, String dayIn,String dayOut){
    this.id=id;
    this.name=name;
    this.ma=ma;
    this.dayIn=dayIn;
    this.dayOut=dayOut;
    DateTimeFormatter fmt=DateTimeFormatter.ofPattern("dd/MM/yyyy");
    LocalDate nIn=LocalDate.parse(dayIn,fmt);
    LocalDate nOut=LocalDate.parse(dayOut,fmt);
    cnt=ChronoUnit.DAYS.between(nIn, nOut);
  }
  public void display(){
    String res="KH";
    if(id<10) res+="0"+id;
    else res+=id;
    System.out.println(res+" "+name+" "+ma+" "+cnt);
  }
}
public class J07046_danhSachLuuTru {
  public static void main(String[] args) throws IOException{
    Scanner sc=new Scanner(new File("KHACH.in"));
    int n=Integer.parseInt(sc.nextLine());
    ArrayList<CUS>arr=new ArrayList<>();
    for(int i=1;i<=n;i++){
      CUS customer=new CUS(i, sc.nextLine().trim(), sc.nextLine(), sc.nextLine(), sc.nextLine());
      arr.add(customer);
    }
    Collections.sort(arr,(a,b)->Long.compare(b.cnt, a.cnt));
    for(CUS x:arr){
      x.display();
    }
  }
}
