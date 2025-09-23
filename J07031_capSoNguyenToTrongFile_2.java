import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.TreeMap;

public class J07031_capSoNguyenToTrongFile_2 {
    public static boolean nt(int n){
        if(n < 2) return false;
        for(int i = 2; i * i <= n; i++){
            if(n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) throws Exception {
        ObjectInputStream ois1 = new ObjectInputStream(new FileInputStream("DATA1.in"));
        ObjectInputStream ois2 = new ObjectInputStream(new FileInputStream("DATA2.in"));

        ArrayList<Integer> arr1 = (ArrayList<Integer>) ois1.readObject();
        ArrayList<Integer> arr2 = (ArrayList<Integer>) ois2.readObject();

        HashSet<Integer> set1 = new HashSet<>(arr1);
        HashSet<Integer> set2 = new HashSet<>(arr2);

        TreeMap<Integer, Integer> result = new TreeMap<>();

        for(int x : set1){
            int y = 1000000 - x;
            if(x < y && set1.contains(y) && nt(x) && nt(y) && !set2.contains(y) && !set2.contains(x)){
                result.put(x, y);
            }
        }

        for(int x : result.keySet()){
            System.out.println(x + " " + result.get(x));
        }
    }
}
