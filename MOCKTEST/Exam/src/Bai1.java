import java.io.*;
import java.util.*;

class _sinusoid_ {
  static class SinhVien implements Comparable<SinhVien> {
    String ID, ten, lop;
    String[] gio; // giờ thi [hh, mm]

    SinhVien(String ID, String ten, String lop) {
      this.ID = ID;
      this.ten = ten;
      this.lop = lop;
    }

    @Override
    public int compareTo(SinhVien other) {
      // So sánh theo giờ thi
      int h1 = Integer.parseInt(this.gio[0]);
      int h2 = Integer.parseInt(other.gio[0]);
      if (h1 != h2) return h1 - h2;

      int m1 = Integer.parseInt(this.gio[1]);
      int m2 = Integer.parseInt(other.gio[1]);
      return m1 - m2;
    }

    @Override
    public String toString() {
      return String.format("%s %s %s %s:%s", ID, ten, lop, gio[0], gio[1]);
    }
  }

  public static void main(String[] args) throws Exception {
    // Đọc danh sách sinh viên
    Scanner sc = new Scanner(new File("SINHVIEN.in"));
    int n = Integer.parseInt(sc.nextLine());
    ArrayList<SinhVien> svList = new ArrayList<>();
    for (int i = 0; i < n; ++i) {
      svList.add(new SinhVien(sc.nextLine(), sc.nextLine(), sc.nextLine()));
    }
    sc.close();

    // Đọc giờ thi và lưu vào HashMap
    sc = new Scanner(new File("CATHI.in"));
    int m = Integer.parseInt(sc.nextLine());
    HashMap<String, String[]> gioThi = new HashMap<>();
    for (int i = 0; i < m; ++i) {
      String svID = sc.nextLine();
      String gio = sc.nextLine();
      gioThi.put(svID, gio.split(":"));
    }
    sc.close();

    // Gán giờ thi cho sinh viên
    for (SinhVien s : svList) {
      s.gio = gioThi.get(s.ID);
    }

    // Sắp xếp theo giờ thi
    Collections.sort(svList);

    // In kết quả
    for (SinhVien s : svList) {
      System.out.println(s);
    }
  }
}
