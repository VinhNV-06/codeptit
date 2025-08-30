import java.util.*;

public class bai22_xaunhiphan {
    static long[] len = new long[94];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        len[1] = 1;
        len[2] = 1;
        for (int i = 3; i <= 92; i++) {
            len[i] = len[i - 2] + len[i - 1];
        }

        while (t-- > 0) {
            int n = sc.nextInt();
            long k = sc.nextLong();
            System.out.println(solve(n, k));
        }
    }

    static char solve(int n, long k) {
        while (true) {
            if (n == 1) return '0';
            if (n == 2) return '1';
            if (k <= len[n - 2]) {
                n = n - 2;
            } else {
                k -= len[n - 2];
                n = n - 1;
            }
        }
    }
}
