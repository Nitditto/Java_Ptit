
import java.util.Scanner;

public class J03004_chuanHoaHT_1 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int t=sc.nextInt();
    sc.nextLine();
    while(t-->0){
      String s=sc.nextLine();
      s=s.toLowerCase().trim();
      String regex=" +";
      String [] res=s.split(regex);
      // for(String x:res) System.out.println(x);
      String name="";
      for(String x:res){
        String cur=String.valueOf(x.charAt(0)).toUpperCase();
        String remain=x.substring(1);
        String r=cur+remain;
        name+=r+" ";
      }
      System.out.println(name);
    }
  }
}
