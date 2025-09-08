
import java.util.Scanner;

public class J03006_soDep1 {
  public static String check(String s){
    int l=0, r=s.length()-1;
    while(l<=r){
      if(s.charAt(l)!=s.charAt(r) || ((s.charAt(r)-'0')%2!=0 || (s.charAt(l)-'0')%2!=0)) return "NO";
      l++;
      r--;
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
