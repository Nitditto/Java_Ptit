
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class J02007_demSoLanXuatHien {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    for(int i=1;i<=t;i++){
      System.out.println("Test "+i+":");
      int n = sc.nextInt();
      int a[]=new int[n];
      Map<Integer,Integer>mp = new HashMap<>();
      for(int j=0;j<n;j++){
        a[j]=sc.nextInt();
        if(!mp.containsKey(a[j])){
          mp.put(a[j],1);
        }
        else mp.put(a[j],mp.get(a[j])+1);
      }
      for(int j=0;j<n;j++){
        if(mp.containsKey(a[j])){
          System.out.println(a[j]+" xuat hien "+ mp.get(a[j])+" lan");
          mp.remove(a[j]);
        }
      }
    }
  }
}
