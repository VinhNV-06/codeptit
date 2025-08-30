import java.util.*;
public class bai6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        if (a==0) {
            if(b==0) {
                System.out.println("VSN");
            }
            else {
                System.out.println("VN");
            }
            
        }
        else {
            double x = - (double)  b/a;
            System.out.printf("%.2f",x);
        }
    }
}
