import java.util.Scanner;

public class J01010_catDoi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            String n = sc.next();
            String res = "";
            boolean ok = true;

            for (int i = 0; i < n.length(); i++) {
                char x = n.charAt(i);
                if (x == '0' || x == '8' || x == '9') {
                    res += "0";
                } else if (x == '1') {
                    res += "1";
                } else {
                    System.out.println("INVALID");
                    ok = false;
                    break;
                }
            }

            if (ok) {
                int i = 0;
                while (i < res.length() && res.charAt(i) == '0') {
                    i++;
                }
                res = res.substring(i);
                if (res.isEmpty()) {
                    System.out.println("INVALID");
                } else {
                    System.out.println(res);
                }
            }
        }
    }
}
