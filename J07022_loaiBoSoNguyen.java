
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class J07022_loaiBoSoNguyen {
  public static void main(String[] args) throws FileNotFoundException{
    Scanner sc=new Scanner(new File("DATA.in"));
    ArrayList<String> se=new ArrayList<>();
    while(sc.hasNext()){
      String token=sc.next();
      try {
        Integer.parseInt(token);
      } catch (NumberFormatException e) {
        se.add(token);
      }
    }
    Collections.sort(se);
    for(String x:se){
      System.out.print(x+" ");
    }
  }
}
