
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class PD{
  private String name;
  private String dv;
  private int GM;
  private int GB;
  public int dif;
  public int id;
  public PD(int id, String name, String dv, int GM, int GB) {
    this.id = id;
    this.name = name;
    this.dv = dv;
    this.GM = GM;
    this.GB = GB;
    this.dif = GB - GM;
}

  public String display(){
    String ma = (id < 10) ? "MH00" + id : "MH0" + id;
    return ma+" "+name+" "+dv+" "+GM+" "+GB+" "+dif;
  }

}
public class J05081_danhSachMatHang {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int t=Integer.parseInt(sc.nextLine());
    ArrayList<PD>arr=new ArrayList<>();
    for (int i = 1; i <= t; i++) {
    String name = sc.nextLine();
    String dv = sc.nextLine();
    int GM = Integer.parseInt(sc.nextLine());
    int GB = Integer.parseInt(sc.nextLine());
    arr.add(new PD(i, name, dv, GM, GB)); 
  }
    Collections.sort(arr,(a,b)->{
       if (b.dif != a.dif) return b.dif - a.dif;
       return a.id - b.id;
    });
    for(PD x:arr){
      System.out.println(x.display());
    }
  }
}
