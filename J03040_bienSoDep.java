import java.util.Scanner;

public class J03040_bienSoDep {

    public static boolean checkIncreasing(String[] res) {
        for (int i = 0; i < res.length - 1; i++) {
            if (Integer.parseInt(res[i]) >= Integer.parseInt(res[i + 1])) {
                return false;
            }
        }
        return true;
    }

    public static boolean checkAllEqual(String[] res) {
        for (int i = 1; i < res.length; i++) {
            if (!res[i].equals(res[0])) {
                return false;
            }
        }
        return true;
    }

    public static boolean checkTripleDouble(String[] res) {
        return res[0].equals(res[1]) && res[1].equals(res[2]) &&
               res[3].equals(res[4]);
    }

    public static boolean checkLuckyNumbers(String[] res) {
        for (String s : res) {
            if (!s.equals("6") && !s.equals("8")) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        while (t-- > 0) {
            String s = sc.nextLine();
            String sSub = s.substring(s.length() - 6); // Lấy phần 5 số cuối
            String[] parts = sSub.split("\\.");
            String[] res = (parts[0] + parts[1]).split(""); // Tách thành mảng từng chữ số

            if (checkIncreasing(res) || checkAllEqual(res) || checkTripleDouble(res) || checkLuckyNumbers(res)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}
