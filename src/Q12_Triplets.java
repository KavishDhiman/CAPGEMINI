import java.util.*;

public class Q12_Triplets {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        int[] a= new int[n];
        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int count=0;
        List<String> triplets=new ArrayList<>();
        for (int i=0;i<n-2;i++){
            for (int j=i+1;j<n-1;j++){
                for (int k=j+1;k<n;k++){
                    if(a[i]+a[j]+a[k]==0){
                        count++;
                        triplets.add("(" + a[i] + ", " + a[j] + ", " + a[k] + ")");
                    }
                }
            }
        }
        System.out.println("Number of distinct triplets: " + count);
        if (count > 0) {
            System.out.println("Triplets:");
            for (String t : triplets) System.out.println(t);
        }
        sc.close();
    }
}