import java.io.*;
import java.util.*;
class KhachHang {
  String ID, ten, gt, ns, dc;

  KhachHang(int ID, String ten, String gt, String ns, String dc) {
    this.ID = String.format("KH%03d", ID);
    this.ten = ten;
    this.gt = gt;
    this.ns = ns;
    this.dc = dc;
  }
}

class MatHang {
  String ID, ten, dv;
  int mua, ban;

  MatHang(int ID, String ten, String dv, int mua, int ban) {
    this.ID = String.format("MH%03d", ID);
    this.ten = ten;
    this.dv = dv;
    this.mua = mua;
    this.ban = ban;
  }
}
public class bai2 {


  public static void main(String[] args) throws Exception {
    Scanner sc = new Scanner(new File("KH.in"));
    int n = Integer.parseInt(sc.nextLine());
    HashMap<String, KhachHang> khMap = new HashMap<>();
    for (int i = 1; i <= n; ++i) {
      khMap.put(String.format("KH%03d", i),
          new KhachHang(i, sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine()));
    }
    sc.close();

    sc = new Scanner(new File("MH.in"));
    int m = Integer.parseInt(sc.nextLine());
    HashMap<String, MatHang> mhMap = new HashMap<>();
    for (int i = 1; i <= m; ++i) {
      mhMap.put(String.format("MH%03d", i),
          new MatHang(i, sc.nextLine(), sc.nextLine(), Integer.parseInt(sc.nextLine()), Integer.parseInt(sc.nextLine())));
    }
    sc.close();

    sc = new Scanner(new File("HD.in"));
    int p = Integer.parseInt(sc.nextLine());
    for (int i = 1; i <= p; ++i) {
      String khID = sc.next();
      String mhID = sc.next();
      int sl = sc.nextInt();

      KhachHang kh = khMap.get(khID);
      MatHang mh = mhMap.get(mhID);

      int thanhTien = mh.ban * sl;
      System.out.printf("HD%03d %s %s %s %s %d %d %d %d%n",
          i, kh.ten, kh.dc, mh.ten, mh.dv, mh.mua, mh.ban, sl, thanhTien);
    }
    sc.close();
  }
}
