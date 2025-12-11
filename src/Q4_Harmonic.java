import java.util.*;

public class Q4_Harmonic {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N for Harmonic Number: ");
        int N = sc.nextInt();

        if (N == 0) {
            System.out.println("N must not be 0.");
            return;
        }

        double harmonic = 0.0;

        for (int i = 1; i <= N; i++) {
            harmonic += 1.0 / i;
        }

        System.out.println(harmonic);
    }
}