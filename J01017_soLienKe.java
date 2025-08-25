import java.util.Scanner;

public class J01017_soLienKe {
  public static String check(String s){
    if (s.length()<2) {
      return "NO";
    }
    for(int i=1;i<s.length();i++){
      int a=s.charAt(i)-'0';
      int b=s.charAt(i-1)-'0';
      if (Math.abs(a-b) != 1) {
        return "NO";
      }
    }
    return "YES";
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t =sc.nextInt();
    sc.nextLine();
    while (t-->0) {
      String s=sc.nextLine();
      System.out.println(check(s));
    }
    // sc.close();
  }
}
