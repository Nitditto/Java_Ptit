import java.util.*;

public class J02022_soXaCach {
    public static boolean isfinal = false;

    public static boolean check(int a[], int n) {
        for (int i = 2; i <= n; i++) {
            if (Math.abs(a[i] - a[i - 1]) == 1)
                return false;
        }
        return true;
    }

    public static void init(int a[], int n) {
        for (int i = 1; i <= n; i++) {
            a[i] = i;
        }
    }

    public static void swap(int[] a, int i, int j) {
        int tmp = a[i];
        a[i] = a[j];
        a[j] = tmp;
    }

    public static void sinh(int a[], int n) {
        int i = n - 1;
        while (i >= 1 && a[i] > a[i + 1]) --i;
        if (i == 0) isfinal = true;
        else {
            int j = n;
            while (a[i] > a[j]) --j;
            swap(a, i, j);
            int l = i + 1, r = n;
            while (l < r) {
                swap(a, l, r);
                l++;
                r--;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int a[] = new int[n + 1];
            init(a, n);
            isfinal = false;
            while (!isfinal) {
                if (check(a, n)) {
                    for (int i = 1; i <= n; i++) {
                        System.out.print(a[i]);
                    }
                    System.out.println();
                }
                sinh(a, n);
            }
            System.out.println(); 
        }
    }
}
