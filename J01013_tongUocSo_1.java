import java.util.Scanner;

public class J01013_tongUocSo_1 {
    public static final int MAX = 2000001;
    public static int[] sumPrimeFactors = new int[MAX];

    public static void preprocess() {
        for (int i = 2; i < MAX; i++) {
            if (sumPrimeFactors[i] == 0) { // i là số nguyên tố
                for (int j = i; j < MAX; j += i) {
                    int temp = j;
                    while (temp % i == 0) {
                        sumPrimeFactors[j] += i;
                        temp /= i;
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        preprocess();
        int t = sc.nextInt();
        long total = 0;
        while (t-- > 0) {
            int n = sc.nextInt();
            total += sumPrimeFactors[n];
        }
        System.out.println(total);
    }
}
