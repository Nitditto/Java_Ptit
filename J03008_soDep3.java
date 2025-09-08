
import java.util.Scanner;

public class J03008_soDep3 {
  public static boolean nt(int n){
    for(int i=2;i*i<=n;i++){
      if(n%i==0) return false;
    }
    return n>=2;
  }
  public static String check(String s){
    int l=0, r=s.length()-1;
    while(l<=r){
      if(s.charAt(l)!=s.charAt(r) || (!nt(s.charAt(l)-'0') || !nt(s.charAt(r)-'0')) ) return "NO";
      l++; r--;
    }
    return "YES";
  }
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int t=sc.nextInt();
    sc.nextLine();
    while(t-->0){
      String s=sc.nextLine();
      System.out.println(check(s));
    }
  }
}
