import java.util.*;

public class J02012_sapXepChen {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    ArrayList<Integer> arr = new ArrayList<>();

    for (int i = 0; i < n; i++) {
      arr.add(sc.nextInt());
    }

    for (int i = 0; i < n; i++) {
      int key = arr.get(i);
      int j = i - 1;

      while (j >= 0 && arr.get(j) > key) {
        arr.set(j + 1, arr.get(j));
        j--;
      }
      arr.set(j + 1, key);

      // In ra bước hiện tại
      System.out.print("Buoc " + i + ": ");
      for (int k = 0; k <= i; k++) {
        System.out.print(arr.get(k) + " ");
      }
      System.out.println();
    }
  }
}
