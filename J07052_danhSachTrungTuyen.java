import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class SV implements Comparable<SV> {
    private String name;
    public String ma;
    private double p1;
    private double p2;
    private double p3;
    public double point;
    public double px;

    public SV(String ma, String name, double p1, double p2, double p3) {
        this.ma = ma;
        this.name = CH(name);
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
        String kv = ma.substring(0, 3);
        if (kv.equals("KV1")) px = 0.5;
        else if (kv.equals("KV2")) px = 1.0;
        else px = 2.5;
        point = p1 * 2 + p2 + p3 + px;
    }

    public static String CH(String s) {
        String arr[] = s.toLowerCase().split("\\s+");
        String res = "";
        for (String x : arr) {
            res+=String.valueOf(x.charAt(0)).toUpperCase()+(x.substring(1))+" ";
        }
        return res.toString().trim();
    }


    private String formatScore(double score) {
        if (score == (int) score) return String.format("%.0f", score);
        else return String.format("%.1f", score);
    }

    public void display(String state) {
        System.out.printf("%s %s %s %s %s\n",
                ma, name, formatScore(px), formatScore(point), state);
    }

    @Override
    public int compareTo(SV other) {
        int cmp = Double.compare(other.point, this.point);
        if (cmp != 0) return cmp;
        return this.ma.compareTo(other.ma);
    }
}

public class J07052_danhSachTrungTuyen {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(new File("THISINH.in"));
        ArrayList<SV> arr = new ArrayList<>();
        int n = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < n; i++) {
            SV stud = new SV(sc.nextLine().trim(),
                    sc.nextLine().trim(),
                    Double.parseDouble(sc.nextLine()),
                    Double.parseDouble(sc.nextLine()),
                    Double.parseDouble(sc.nextLine()));
            arr.add(stud);
        }
        int cnt = Integer.parseInt(sc.nextLine());
        Collections.sort(arr);

        // Diem chuẩn ban đầu
        double diemChuan = arr.get(cnt - 1).point;

        // Mở rộng thêm cho các thí sinh bằng điểm chuẩn
        while (cnt < arr.size() && arr.get(cnt).point == diemChuan) {
            cnt++;
        }

        System.out.printf("%.1f\n", diemChuan);
        for (int i = 0; i < arr.size(); i++) {
            String state = (i < cnt) ? "TRUNG TUYEN" : "TRUOT";
            arr.get(i).display(state);
        }
    }
}
