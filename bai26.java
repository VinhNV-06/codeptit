import java.util.Scanner;
public class bai26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i=0;i<t;i++){
            int n = sc.nextInt();
            long[] a = new long[n];
            for(int j = 0;j<n;j++){
                a[j] = sc.nextLong();
            }
            boolean check = true;
            for(int j =0;j<n/2;j++){
                if(a[j] != a[n-j-1]){
                    check = false;
                    break;
                }
            }
            if(check) System.out.println("YES");
            else System.out.println("NO");
        }
    }
}
