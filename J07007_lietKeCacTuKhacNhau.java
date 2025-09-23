import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import java.util.TreeSet;

public class J07007_lietKeCacTuKhacNhau {
  public static void main(String[] args) throws IOException{
    Scanner sc = new Scanner(new File("VANBAN.in"));
    TreeSet<String> se=new TreeSet<>();
    while(sc.hasNext()){
      String token=sc.next().toLowerCase();
      se.add(token);
    }
    for(String w:se) 
      System.out.println(w);
  }
}
