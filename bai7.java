import java.util.*;
public class bai7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i = 0;i<t;i++){
            long n = sc.nextLong();
            if(sont(n)) {
                System.out.println("YES");
            }
            else {
                System.out.println("NO");
            }
        }
    }
    public static boolean sont(long n) {
        if (n<2) return false;
        for(long i = 2; i<= (long) Math.sqrt(n);i++){
            if(n%i==0) {
                return false;
            }
        }
        return true;

    }
}
