import java.util.Scanner;

public class bai21_tinhluythua {
    static final long MOD = 1000000007;

    static long powerMod(long a, long b) {
        long result = 1;
        a %= MOD; 
        while (b > 0) {
            if ((b & 1) == 1) {
                result = (result * a) % MOD;
            }
            a = (a * a) % MOD; 
            b >>= 1;      
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            long a = sc.nextLong();
            long b = sc.nextLong();
            if (a == 0 && b == 0) break; 

            System.out.println(powerMod(a, b));
        }
    }
}
