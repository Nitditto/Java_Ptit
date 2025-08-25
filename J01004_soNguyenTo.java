import java.util.Scanner;

public class J01004_soNguyenTo {
  public static String nt(long n){
    if(n < 2) return "NO";
    for(int i = 2; i <= Math.sqrt(n); i++){
      if(n % i == 0) return "NO";
    }
    return "YES";
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while (t-- > 0) {
      long n = sc.nextLong();
      System.out.println(nt(n));
    }
    sc.close();
  }
}
