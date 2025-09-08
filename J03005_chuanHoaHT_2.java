
import java.util.Scanner;

public class J03005_chuanHoaHT_2 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int t=sc.nextInt();
    sc.nextLine();
    while(t-->0){
      String s=sc.nextLine();
      s=s.toLowerCase().trim();
      String regex=" +";
      String [] res=s.split(regex);
      String last=", "+res[0].toUpperCase();
      String first = "";
      for(int i=1;i<res.length;i++){
        String cur=String.valueOf(res[i].charAt(0)).toUpperCase()+res[i].substring(1).toLowerCase();
        first+=cur;
        if(i<res.length-1) first+=" ";
      }
      String name=first+last;
      System.out.println(name);
    }
  }
}
