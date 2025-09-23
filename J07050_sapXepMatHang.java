
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class PD{
  private int id;
  private String name;
  private String group_pd;
  private double gm;
  private double gb;
  public double ln;
  public PD(int id,String name, String group_pd, double gm, double gb){
    this.id=id;
    this.name=name;
    this.group_pd=group_pd;
    this.gm=gm;
    this.gb=gb;
    ln=gb-gm;
  }
  public void display(){
    String ma = String.format("MH%02d", id);
    System.out.printf("%s %s %s %.2f\n",ma,name,group_pd,ln);
  }
}
public class J07050_sapXepMatHang {
  public static void main(String[] args) throws IOException{
    Scanner sc=new Scanner(new File("MATHANG.in"));
    int n=Integer.parseInt(sc.nextLine());
    ArrayList<PD> arr=new ArrayList<>();
    for(int i=1;i<=n;i++){
      PD product=new PD(i, sc.nextLine(),sc.nextLine() ,Double.parseDouble(sc.nextLine()), Double.parseDouble(sc.nextLine()));
      arr.add(product);
    }
    Collections.sort(arr,(a,b)->Double.compare(b.ln,a.ln));
    for(PD x: arr){
      x.display();
    }
  }
}
