
import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class J07001_docFileVanBan {
  public static void main(String[] args) throws FileNotFoundException{
    Scanner sc=new Scanner(new File("DATA.in"));
    while(sc.hasNextLine()){
      System.out.println(sc.nextLine());
    }
  }
}
