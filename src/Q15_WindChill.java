import java.util.*;

public class Q15_WindChill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter temperature t (in Fahrenheit): ");
        double t = sc.nextDouble();

        System.out.print("Enter wind speed v (in mph): ");
        double v = sc.nextDouble();

        if (Math.abs(t) > 50) {
            System.out.println("Invalid input: |t| must be <= 50.");
            sc.close();
            return;
        }
        if (v < 3 || v > 120) {
            System.out.println("Invalid input: v must be between 3 and 120 (inclusive).");
            sc.close();
            return;
        }

        double w = 35.74 + 0.6215 * t + (0.4275 * t - 35.75) * Math.pow(v, 0.16);

        System.out.printf("Wind chill = %.4f%n", w);
        sc.close();
    }
}