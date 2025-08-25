import java.util.Scanner;

public class J01013 {
    static final int MAX = 2000001;
    static int[] primeFactorSum = new int[MAX];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
for (int i = 2; i < MAX; i++) {
            if (primeFactorSum[i] == 0) { 
                for (int j = i; j < MAX; j += i) {
                    primeFactorSum[j] += i;
                }
            }
        }

        long total = 0;
        for (int i = 0; i < N; i++) {
            int x = sc.nextInt();
            total += primeFactorSum[x];
        }

        System.out.println(total);
    }
}
