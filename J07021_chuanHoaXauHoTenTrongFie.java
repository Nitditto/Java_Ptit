
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class J07021_chuanHoaXauHoTenTrongFie {
  public static void main(String[] args) throws IOException{
    Scanner sc=new Scanner(new File("DATA.in"));
    ArrayList<String> arr=new ArrayList<>();
    while(true){
      String s=sc.nextLine();
      if(s.trim().equals("END")){
        break;
      }
      s=s.toLowerCase().trim();
      String res[]=s.split(" +");
      String cur="";
      for(String x: res){
        cur+=String.valueOf(x.charAt(0)).toUpperCase()+x.substring(1)+" ";
      }
      arr.add(cur);
    }
    for(String x:arr){
      System.out.println(x);
    }
  }
}
