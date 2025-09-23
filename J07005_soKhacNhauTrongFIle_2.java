import java.io.*;
import java.util.*;

public class J07005_soKhacNhauTrongFIle_2 {
    public static void main(String[] args) throws IOException {
        DataInputStream dis = new DataInputStream(new FileInputStream("DATA.IN"));
        TreeMap<Integer, Integer> mp = new TreeMap<>();
        try {
            while (true) {
                int num = dis.readInt();
                if (!mp.containsKey(num)) {
                    mp.put(num, 1);
                } else {
                    mp.put(num, mp.get(num) + 1);
                }
            }
        } catch (EOFException e) {
        }
        dis.close();

        for (Map.Entry<Integer, Integer> entry : mp.entrySet()) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
    }
}
