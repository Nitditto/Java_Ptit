import java.util.*;

class Time {
    private int h, m, s;

    public Time(int h, int m, int s) {
        this.h = h;
        this.m = m;
        this.s = s;
    }

    public int getTotalSeconds() {
        return h * 3600 + m * 60 + s;
    }

    @Override
    public String toString() {
        return h + " " + m + " " + s;
    }
}

public class J05033_sapXepThoiGian {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        List<Time> list = new ArrayList<>();

        while (t-- > 0) {
            int h = sc.nextInt();
            int m = sc.nextInt();
            int s = sc.nextInt();
            list.add(new Time(h, m, s));
        }

        list.sort((a, b) -> a.getTotalSeconds() - b.getTotalSeconds());

        for (Time time : list) {
            System.out.println(time);
        }
    }
}
