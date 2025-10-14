
import java.util.HashMap;
import java.util.Scanner;

public class J08012_hinhSao {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    boolean ok=true;
    int center=-1;
    HashMap<Integer,Integer>mp=new HashMap<>();
    for(int i=0;i<n-1;i++){
      int x=sc.nextInt();
      int y=sc.nextInt();
      if (!mp.containsKey(x)) {
        mp.put(x, 1);
      } else {
        mp.put(x, mp.get(x) + 1);
      }
      if (!mp.containsKey(y)) {
        mp.put(y, 1);
      } else {
        mp.put(y, mp.get(y) + 1);
      }
      if(mp.get(x)==n-1){
        if(center==-1){
          center=x;
        }
        else if(center!=x){
          ok=false;
          break;
        }
      }
      if(mp.get(y)==n-1){
        if(center==-1){
          center=y;
        }
        else if(center!=y){
          ok=false;
          break;
        }
      }
    }
    System.out.println(ok && center!=-1 ? "Yes" : "No");
  }
}
