
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;


public class J07015_soNguyenToTrongFileNP {
  public static boolean nt(int n){
    for(int i=2;i*i<=n;i++){
      if(n%i==0) return false;
    }
    return n>=2;
  }
  public static void main(String[] args) throws IOException, ClassNotFoundException{
    ObjectInputStream ois=new ObjectInputStream(new FileInputStream("SONGUYEN.in"));
    ArrayList<Integer> arr= (ArrayList<Integer>) ois.readObject();
    TreeMap<Integer,Integer> mp=new TreeMap<>();
    for(int num:arr){
      if(nt(num)){
        if(!mp.containsKey(num)) mp.put(num, 1);
        else mp.put(num, mp.get(num)+1);
      }
    }
    for (Map.Entry<Integer, Integer> entry : mp.entrySet()){
      System.out.println(entry.getKey()+" "+entry.getValue());
    }
  }
}
