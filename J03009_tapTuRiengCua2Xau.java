
import java.util.*;

public class J03009_tapTuRiengCua2Xau {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int t=sc.nextInt();
    sc.nextLine();
    while(t-->0){
      String s1=sc.nextLine();
      String s2=sc.nextLine();
      HashSet<String> se=new HashSet<>();
      String arr2[]=s2.split(" +");
      String arr1[]=s1.split(" +");
      Arrays.sort(arr1);
      for(String x:arr2){
        se.add(x);
      }
      HashSet<String> save=new HashSet<>();
      for(String x:arr1){
        if(!se.contains(x)){
             save.add(x);
        }
      }
      ArrayList<String> res = new ArrayList<>(save);
      Collections.sort(res);
      for(String x:res){
        System.out.print(x+" ");
      }
      System.out.println();
    }
  }
}
