import java.util.*;

public class bai28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        int m = sc.nextInt();
        
        int[] checkA = new int[1001];
        int[] checkB = new int[1001];
        
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            checkA[x] = 1; 
        }
        
        for (int i = 0; i < m; i++) {
            int x = sc.nextInt();
            checkB[x] = 1; 
        }
        
        for (int i = 1; i <= 1000; i++) {
            if (checkA[i] == 1 || checkB[i] == 1) {
                System.out.print(i + " ");
            }
        }
    }
}
