import java.util.*;

public class J02010_sapXepDoiChoTT {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    ArrayList<Integer> arr = new ArrayList<>();
    for (int i = 0; i < n; i++) {
        arr.add(sc.nextInt());
    }

    for (int i = 0; i < n - 1; i++) {
      for (int j = i + 1; j < n; j++) {
        if (arr.get(i) > arr.get(j)) {
          Collections.swap(arr, i, j);
        }
      }
      System.out.print("Buoc " + (i + 1) + ": ");
      for (int x : arr) {
        System.out.print(x + " ");
      }
      System.out.println();
    }
    sc.close();
  }
}
