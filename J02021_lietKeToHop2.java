
import java.util.*;

public class J02021_lietKeToHop2 {
  public static void init(int a[],int n,int k){
    for(int i=1;i<=k;i++){
      a[i]=i;
    }
  }
  public static boolean isfinal=false;
  public static void sinh(int n,int k,int a[]){
    int i=k;
    while(i>=1 && a[i]==n-k+i) i--;
    if(i==0) isfinal=true;
    else{
      a[i]++;
      for(int j=i+1;j<=k;j++){
        a[j]=a[j-1]+1;
      }
    }
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n=sc.nextInt();
    int k=sc.nextInt();
    int a[]=new int[k+1];
    init(a,n,k);
    int cnt=0;
    while (!isfinal) {
      for(int i=1;i<=k;i++){
        System.out.print(a[i]);
      }
      System.out.print(" ");
      cnt+=1;
      sinh(n, k, a);
    }
    System.out.println();
    System.out.println("Tong cong co "+cnt+ " to hop");
  }
}