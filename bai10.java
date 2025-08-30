import java.util.*;
public class bai10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i = 1 ; i<=t;i++){
            long n = sc.nextLong();
            if(check(n)){
                System.out.println("YES");
            }
            else {
                System.out.println("NO");
            }
        }

    }
    public static boolean check(long n ) {
        if(n==0 || n ==1) return true;
        long a = 0 ; 
        long b = 1;
        while(b<n) {
            long c = a + b;
            a = b;
            b=c;
        }
        return b == n;
    }
}