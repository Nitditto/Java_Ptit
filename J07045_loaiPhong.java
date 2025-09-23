import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class LoaiPhong implements Comparable<LoaiPhong> {
    private String line;
    private String KH;
    public String name;
    private String fee_day;
    private String fee;

    public LoaiPhong(String line) {
        this.line = line;
        String[] res = line.split("\\s+");
        KH = res[0];
        name = res[1];
        fee_day = res[2];
        fee = res[3];
    }

    @Override
    public int compareTo(LoaiPhong other) {
        return this.name.compareTo(other.name);
    }

    @Override
    public String toString() {
        return KH + " " + name + " " + fee_day + " " + fee;
    }
}

public class J07045_loaiPhong {
    public static void main(String[] args) throws IOException {
        ArrayList<LoaiPhong> ds = new ArrayList<>();
        Scanner in = new Scanner(new File("PHONG.in"));
        int n = Integer.parseInt(in.nextLine());
        while (n-- > 0) {
            ds.add(new LoaiPhong(in.nextLine()));
        }
        Collections.sort(ds);
        for (LoaiPhong tmp : ds) {
            System.out.println(tmp);
        }
    }
}
