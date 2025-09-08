
import java.util.*;

public class J02034_boSungDaySo {
  public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
    int n=sc.nextInt();
    ArrayList<Integer> arr=new ArrayList<>();
    for (int i = 0; i < n; i++) {
     arr.add(sc.nextInt());   
    }
    Collections.sort(arr);
    // System.out.println(arr.get(n));
    boolean check=false;
    for(int i=1;i<=arr.get(n-1);i++){
      if(!arr.contains(i)){
        System.out.println(i);
        check=true;
      }
    }
    if(!check) System.out.println("Excellent!");
  }
}
