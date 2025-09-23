import java.math.BigInteger;
import java.util.Scanner;

public class J03013_hieuSoNguyenLon1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            String a = sc.next();
            String b = sc.next();
            BigInteger x = new BigInteger(a);
            BigInteger y = new BigInteger(b);
            String res = x.subtract(y).abs().toString();

            int maxLen = Math.max(a.length(), b.length());
            while (res.length() < maxLen) {
                res = "0" + res;
            }

            System.out.println(res);
        }
    }
}
