import java.util.Scanner;

public class bai5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i = 1 ; i<= t;i++){
            long n = sc.nextInt();
            long tong = n * (n+1) / 2;
            System.out.println(tong);
    }
}
}
