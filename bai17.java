import java.util.Scanner;
public class bai17 {
    public static long sontMax(long n){
        long maxPrime = -1;
        for(int i=2;i<=Math.sqrt(n);i++){
            while(n%i==0){
                maxPrime = i;
                n/=i;
            }
        }
        if(n!=1) {
            maxPrime = n;
        }
        return maxPrime;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i =0;i<t;i++){
            long n = sc.nextLong();
            System.out.println(sontMax(n));
        }
    }
}
