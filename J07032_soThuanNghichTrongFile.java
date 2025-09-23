
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

public class J07032_soThuanNghichTrongFile {
  public static boolean pali(String s){
    if(s.length()%2==0 || s.length()<=1) return false;
    int l=0, r=s.length()-1;
    while(l<=r){
      if(s.charAt(l)!=s.charAt(r) || ((s.charAt(r)-'0')%2==0 || (s.charAt(l)-'0')%2==0)){
        return false;
      } 
      l++; r--;
    }
    return true;
  }
  public static void main(String[] args) throws IOException, ClassNotFoundException{
    ObjectInputStream ois1=new ObjectInputStream(new FileInputStream("DATA1.in"));
    ObjectInputStream ois2=new ObjectInputStream(new FileInputStream("DATA2.in"));
    TreeMap<Integer,Integer>mp1=new TreeMap<>();
    TreeMap<Integer,Integer>mp2=new TreeMap<>();
    ArrayList<Integer>arr1=(ArrayList<Integer>)ois1.readObject();
    ArrayList<Integer>arr2=(ArrayList<Integer>)ois2.readObject();
    for(int x:arr1){
      if(!mp1.containsKey(x)){
        mp1.put(x, 1);
      }
      else mp1.put(x, mp1.get(x)+1);
    }
    for(int x:arr2){
      if(!mp2.containsKey(x)){
        mp2.put(x, 1);
      }
      else mp2.put(x, mp2.get(x)+1);
    }
    int cnt=0;
    for(Map.Entry<Integer,Integer> entry:mp1.entrySet()){
      int x=entry.getKey();
      if(mp2.containsKey(x) && pali(String.valueOf(x)))
      {
        System.out.println(x+" "+(entry.getValue()+mp2.get(x)));
        cnt+=1;
        if(cnt==10) break;
      }
    }
  }
}
