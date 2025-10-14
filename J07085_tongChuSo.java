
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;

public class J07085_tongChuSo {
  public static String NUM(String s){
    String res="";
    long tong=0;
    for(int i=0;i<s.length();i++){
      if(Character.isDigit(s.charAt(i))){
        if(res.isEmpty() && s.charAt(i)=='0') continue;
        else {
          res+=String.valueOf(s.charAt(i));
          tong+=s.charAt(i)-'0';
        }
      }
    }
    return res+" "+String.valueOf(tong);
  }
  public static void main(String[] args) throws IOException, ClassNotFoundException{
    ObjectInputStream ois=new ObjectInputStream(new FileInputStream("DATA.in"));
    ArrayList<String> list=(ArrayList<String>)ois.readObject();
    for(String x:list){
      System.out.println(NUM(x));
    }

  }
}
