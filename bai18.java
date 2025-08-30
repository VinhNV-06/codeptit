import java.util.Scanner;

public class bai18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        int sum =0;
        for( char c : Long.toString(n).toCharArray()){
            if(c== '4' || c=='7') {
                sum++;
            }
        }
        if(sum==4 || sum==7) System.out.println("YES");
        else System.out.println("NO");
    }
}
