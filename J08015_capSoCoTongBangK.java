
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class J08015_capSoCoTongBangK {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int t=sc.nextInt();
    while (t-->0) {
      int n=sc.nextInt();
      int k=sc.nextInt();
      ArrayList<Long>arr=new ArrayList<>();
      HashMap<Long,Integer>mp = new HashMap<>();
      for(int i=0;i<n;i++){
        long x=sc.nextLong();
        if(!mp.containsKey(x)){
          mp.put(x, 1);
        }
        else mp.put(x, mp.get(x)+1);
      }
      long cnt=0;
      for (HashMap.Entry<Long, Integer> en : mp.entrySet()) {
          Long key = en.getKey();
          Integer val = en.getValue();
          Long remain=k-key;
          if (!mp.containsKey(remain)) continue;
          if(remain.equals(key)){
            cnt+=(long)val*(val-1)/2;
          }
          else if(remain>key){
            Integer val_remain=mp.get(remain);
            cnt+=(long)val*val_remain;
          }
      }
      System.out.println(cnt);
    }
  }
}
