
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class J07029_soNguyenToLNtrongFile {
  public static boolean nt(int n){
    for(int i=2;i*i<=n;i++){
      if(n%i==0) return false;
    }
    return n>=2;
  }
  public static void main(String[] args) throws IOException, ClassNotFoundException{
    ObjectInputStream ois = new ObjectInputStream(new FileInputStream("DATA.in"));
    HashMap<Integer,Integer> mp=new HashMap<>();
    ArrayList<Integer>sc=(ArrayList<Integer>) ois.readObject();
    ArrayList<Integer> arr = new ArrayList<>();
    for(int num:sc){
      if(nt(num)){
        if(!mp.containsKey(num)){
          mp.put(num, 1);
          arr.add(num);
        }
        else mp.put(num, mp.get(num)+1);
      }
    }
    Collections.sort(arr, Collections.reverseOrder());
    for(int i=0;i<10;i++){
      System.out.println(arr.get(i)+" "+mp.get(arr.get(i)));
    }
  }
}
