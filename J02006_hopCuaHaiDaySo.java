
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class J02006_hopCuaHaiDaySo {
  public static void main(String[] args) {
    Scanner sc  = new Scanner(System.in);
    int n = sc.nextInt();
    int m = sc.nextInt();
    Set<Integer> se = new TreeSet<>();
    for (int i = 0; i < n; i++) {
      se.add(sc.nextInt());   
    }
    for(int i=0; i < m; i++){
      se.add(sc.nextInt());   
    }
    for(int i : se){ 
      System.out.print(i+" ");
    }
  }
}
