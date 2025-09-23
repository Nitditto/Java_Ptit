import java.util.Scanner;

public class J03025_xauDoiXung {
    public static String check(String s) {
        int l = 0, r = s.length() - 1;
        int cnt = 0;

        while (l < r) {
            if (s.charAt(l) != s.charAt(r)) {
                cnt++;
            }
            l++;
            r--;
        }

        // Nếu chuỗi có độ dài chẵn → cần đúng 1 cặp sai
        // Nếu chuỗi có độ dài lẻ → cho phép 0 hoặc 1 cặp sai
        if (cnt == 1 || (cnt == 0 && s.length() % 2 == 1)) {
            return "YES";
        }
        return "NO";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            String s = sc.next();
            System.out.println(check(s));
        }
    }
}
