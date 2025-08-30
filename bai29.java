import java.util.Scanner;

public class bai29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i=1;i<=t;i++){
            int n = sc.nextInt();
            int[] a = new int[n];
            boolean[] visited = new boolean[n];
            for(int j=0;j<n;j++){
                a[j] = sc.nextInt();
                visited[j] = false;
            }
            System.out.println("Test " + i + ":");
            for(int j = 0;j<n;j++){
                if(!visited[j]) {
                    int cnt = 1;
                    for(int k = j+1;k<n;k++){
                        if(a[k] == a[j]) {
                            cnt++;
                            visited[k] = true;
                        }
                    }
                    System.out.println(a[j] + " xuat hien " + cnt + " lan");
                }
            }

        }
        sc.close();
    }
}
