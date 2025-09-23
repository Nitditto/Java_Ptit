
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class J07040_lietKeTheoThuTuXuatHien {
  public static void main(String[] args) throws IOException, ClassNotFoundException{
    ObjectInputStream ois=new ObjectInputStream(new FileInputStream("NHIPHAN.in")
    );
    Scanner sc=new Scanner(new File("VANBAN.in"));
    ArrayList<String> arr=(ArrayList<String>)ois.readObject();
    HashSet<String>se1=new HashSet<>();
    Set<String> se2 = new LinkedHashSet<>();
    
    while(sc.hasNext()){
      String token=sc.next().toLowerCase();
      se2.add(token);
    }
    for(String x:arr){
      String words[]=x.toLowerCase().split("\\s+");
      for(String w:words){
        se1.add(w);
      }
    }
    for(String x:se2){
      if(se1.contains(x)){
        System.out.println(x);
      }
    }
  }
}
