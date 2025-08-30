import java.util.Scanner;
public class bai20 {
    public static boolean checkso(long n) {
        long sum = 0;
        while (n>0){
            sum += n%10;
            n/=10;
        }
        if(sum%10==0) return true;
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();   
        for(int i=0;i<t;i++){
            String n = sc.next();
            boolean check = true;
            long num = Long.parseLong(n);
            for(int j = 0; j<n.length()-1;j++){
                int a = n.charAt(j) - '0';
                int b = n.charAt(j+1) - '0';
                if(Math.abs(a-b) != 2){
                    check = false;
                    break;
                }
            }
            if(check && checkso(num))System.out.println("YES");
            else System.out.println("NO");
        }
    }
}
