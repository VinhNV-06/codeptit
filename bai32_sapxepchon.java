import java.util.Scanner;
public class bai32_sapxepchon {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        //nhap day so
        for(int i =0;i<n;i++){
            a[i] = sc.nextInt();
        }
        for(int i =0;i<n-1;i++){
            int minIndex = i;
            for(int j = i+1;j<n;j++){
                if(a[j]<a[minIndex]){
                    minIndex = j;
                }
            }
            int swap = a[i];
            a[i] = a[minIndex];
            a[minIndex] = swap;
            System.out.print("Buoc "+(i+1)+": ");
            for(int k =0;k<n;k++){
                System.out.print(a[k]+" ");
            }
            System.out.println();
        }

    }
}
