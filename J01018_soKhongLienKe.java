
import java.util.Scanner;

public class J01018_soKhongLienKe {
  public static  String check(String s){
    int total=s.charAt(0)-'0';
    for (int i = 1; i < s.length(); i++) {
      total+=s.charAt(i)-'0';
      if(Math.abs(s.charAt(i)-s.charAt(i-1))!=2){
        return "NO";
      }
    }
    return total%10==0 ? "YES" : "NO";
  }
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int t= sc.nextInt();
    sc.nextLine();
    while (t-->0) {
      String s = sc.nextLine();
      System.out.println(check(s));
    }
  }
}
