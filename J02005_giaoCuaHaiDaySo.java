
import java.util.*;


public class J02005_giaoCuaHaiDaySo {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int m = sc.nextInt();
    Set<Integer> se1= new HashSet<>();
    TreeSet<Integer> giao = new TreeSet<>();
    for (int i = 0; i < n; i++) {
     se1.add(sc.nextInt());   
    }
    for(int i=0;i<m;i++){
      int x = sc.nextInt();
      if(se1.contains(x)) giao.add(x);
    }
    for(int x :giao) System.out.print(x+" ");
  }
}
