import java.util.Scanner;
public class bai19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i =0;i<t;i++){
            String n = sc.next();
            boolean check = true;
            for(int j = 0; j<n.length()-1;j++){
                int a = n.charAt(j) - '0';
                int b = n.charAt(j+1) - '0';
                if(Math.abs(a-b) != 1){
                    check = false;
                    break;
                }
            }
            if(check) System.out.println("YES");
            else System.out.println("NO");

        }
    }
}
