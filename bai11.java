import java.util.Scanner;

public class bai11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt(); // số bộ test
        for(int i = 1; i <= t; i++) {
            long n = sc.nextLong();
            System.out.print("Test " + i + ": ");
            for(long j = 2; j * j <= n; j++) {
                int cnt = 0;
                while(n % j == 0) {
                    cnt++;
                    n /= j;
                }
                if(cnt > 0) {
                    System.out.print(j + "(" + cnt + ") ");
                }
            }
            if(n > 1) {
                System.out.print(n + "(1)");
            }
            System.out.println();
        }
    }
}
