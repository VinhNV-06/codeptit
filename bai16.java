import java.util.Scanner;

public class bai16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        long sum =0;
        for(int i = 0;i<t;i++){
            long n = sc.nextLong();
            for(long j = 2; j * j <= n;j++){
                while(n%j==0){
                    sum+=j;
                    n/=j;
                }
            }
            if(n>1) {
                sum+=n;
            }
    }
    System.out.println(sum);
}
}
