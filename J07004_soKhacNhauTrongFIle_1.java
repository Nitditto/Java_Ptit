
import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class J07004_soKhacNhauTrongFIle_1 {
  public static void main(String[] args) throws FileNotFoundException{
    Scanner sc=new Scanner(new File("DATA.in"));
    TreeMap<Integer,Integer>mp=new TreeMap<>();
    while(sc.hasNext()){
      String token=sc.next();
      try {
        int num=Integer.parseInt(token);
        if(!mp.containsKey(num)){
          mp.put(num, 1);
        }
        else mp.put(num, mp.get(num)+1);
      } catch (NumberFormatException e) {
      }
    }
    for(Integer i: mp.keySet()){
      System.out.println(i +" "+mp.get(i));
    }
  }
}
