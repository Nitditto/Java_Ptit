
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class J07008_dayConTangDan {

    static int n;
    static int[] a;
    static List<String> res = new ArrayList<>();
    static List<Integer> current = new ArrayList<>();

    public static String convert(List<Integer> arr) {
        String s = "";
        for (int x : arr) {
            s = s + x + " ";
        }
        return s.trim();
    }

    public static void backtrack(int st) {
        for (int i = st; i < n; i++) {
            if (current.isEmpty() || a[i] > current.get(current.size() - 1)) {
                current.add(a[i]);
                if (current.size() >= 2) {
                    res.add(convert(current));
                }
                backtrack(i + 1);
                current.remove(current.size() - 1);
            }
        }
    }

    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DAYSO.in"));
        n = Integer.parseInt(sc.next());
        a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        backtrack(0);
        Collections.sort(res);
        for (String s : res) {
            System.out.println(s);
        }
    }
}
