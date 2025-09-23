import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class J07002_tinhTong {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
        long tong = 0;

        while (sc.hasNext()) {
            String token = sc.next();
            try {
                int num = Integer.parseInt(token);
                tong += num;
            } catch (NumberFormatException e) {
                // bỏ qua nếu không phải số nguyên
            }
        }

        System.out.println(tong);
    }
}
