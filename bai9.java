import java.util.*;
public class bai9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for (int i = 1; i<=t ;i++) {
            long n = sc.nextLong();
            System.out.println(fibo(n));

        }
    }
    public static long fibo(long n ) {
        if(n==1 || n==2) return 1;
        long f1 = 1 , f2 = 1 , fn = 0;
        for(int i = 3 ; i<=n ; i++){
            fn = f1 + f2 ;
            f1 = f2;
            f2 = fn;

        }
        return fn;
    }
}
