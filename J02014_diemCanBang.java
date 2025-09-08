
import java.util.*;

public class J02014_diemCanBang {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t=sc.nextInt();
    while (t-->0) {
      int n = sc.nextInt();
      ArrayList<Integer> a=new ArrayList<Integer>();
      for(int i=0;i<n;i++) a.add(sc.nextInt());
      int p=-1;
      int[] tongR =new int[n];
      for(int i=n-1;i>=0;i--){
        if(i==n-1) tongR[i]=a.get(i);
        else{
          tongR[i]+=tongR[i+1]+a.get(i);
        }
      }
      int[] tongL =new int[n];
      for(int i=0;i<n;++i){
        if(i==0) tongL[i]=a.get(i);
        else tongL[i]+=tongL[i-1]+a.get(i);
      }
      for(int i=0;i<n;i++){
        if(tongL[i]==tongR[i]){
          System.out.println(i+1);
          p=1;
          break;
        }
      }
      if(p==-1) System.out.println(p);
    }
  }
}
