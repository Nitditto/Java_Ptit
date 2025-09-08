
import java.util.Scanner;

public class J03007_soDep2 {
  public static String check(String s){
    if(s.charAt(0)!='8' && s.charAt(s.length()-1)!='8') return "NO";
    int sum=0;
    for(int i=0;i<s.length();i++){
      sum+=s.charAt(i)-'0';
    }
    return (sum%10==0) ? "YES" : "NO";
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
