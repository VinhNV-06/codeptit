import java.util.Scanner;
public class bai30 {
            public static long gcd (long a, long b){
            while(b!=0){
                long temp = a%b;
                a=b;
                b =  temp;
            }
            return a;
        }
        public static long lcm(long a, long b){
            return a/gcd(a,b) * b;
        }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i=0;i<t;i++){
            long n = sc.nextLong();
            long res = 1;
            for(int j =2;j<=n;j++){
                res = lcm(res,j);
            }
            System.out.println(res);

        }
    }
}
