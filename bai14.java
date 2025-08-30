import java.util.Scanner;

public class bai14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i =0;i<t;i++){
            long a = sc.nextInt();
            long b = sc.nextInt();
            long ucln = gcd(a, b);
            long bcnn = lcm(a, b);
            System.out.println(bcnn + " " + ucln);
        }

    }
    public static long gcd(long a,long b){
        while(b!=0){
            long r = a%b;
            a=b;
            b=r;
        }
        return a;
    }
    public static long lcm(long a,long b) {
        return a/ gcd(a,b) * b;
    }
}
