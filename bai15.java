import java.util.Scanner;
public class bai15 {
    public static long kt(long n) {
        if(n%2!=0)  return 0;
        int cnt = 0;
        for(long i = 1;i<=Math.sqrt(n);i++){
            if(n%i==0){
                long j = n/i;
                if(i%2==0) cnt++;
                if(j%2==0 && j!=i) cnt++;
            }
        }
        return cnt;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i = 0;i<t;i++){
            long n = sc.nextInt();
            System.out.println(kt(n));
        }
    }
}
