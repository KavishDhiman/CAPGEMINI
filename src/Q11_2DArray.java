import java.util.*;

public class Q11_2DArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows(M): ");
        int m = sc.nextInt();
        System.out.println("Enter the number of columns(n): ");
        int n = sc.nextInt();
        int arr[][] = new int[m][n];
        System.out.println("Enter M+N numbers");
        for(int i=0;i<m;i++){
            for (int j=0;j<n;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}