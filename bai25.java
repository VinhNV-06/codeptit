import java.util.Scanner;
public class bai25 {
    public static boolean check(long n) {
        if(n<0) return false;
        long sq = (long) Math.sqrt(n);
        return (sq*sq==n);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i =0;i<t;i++){ 
            long n = sc.nextLong();
            if(check(n)) System.out.println("YES");
            else System.out.println("NO");

    }
}
}
