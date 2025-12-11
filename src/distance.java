/*import java.util.*;
public class distance {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter value of x");
        System.out.println("enter value of y");
        int x = sc.nextInt();
        int y = sc.nextInt();
        double dist=Math.sqrt(Math.pow(x,2)+Math.pow(y,2));
        System.out.println("The dostance of X and Y from origin is :" + dist);
    }
}
*/
/*
//QUADRATIC question 4

import java.util.*;

public class distance {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a: ");
        double a = sc.nextDouble();

        System.out.print("Enter b: ");
        double b = sc.nextDouble();

        System.out.print("Enter c: ");
        double c = sc.nextDouble();

        double delta = b * b - 4 * a * c;  // discriminant

        if (delta < 0) {
            System.out.println("Roots are imaginary (delta < 0)");
        } else {
            double root1 = (-b + Math.sqrt(delta)) / (2 * a);
            double root2 = (-b - Math.sqrt(delta)) / (2 * a);

            System.out.println("Root 1 = " + root1);
            System.out.println("Root 2 = " + root2);
        }

        sc.close();
    }
}
*/

import java.util.*;

public class distance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter temperature t (in Fahrenheit): ");
        double t = sc.nextDouble();

        System.out.print("Enter wind speed v (in mph): ");
        double v = sc.nextDouble();

        // Validate domain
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

        // Compute wind chill: w = 35.74 + 0.6215*t + (0.4275*t - 35.75) * v^0.16
        double w = 35.74 + 0.6215 * t + (0.4275 * t - 35.75) * Math.pow(v, 0.16);

        System.out.printf("Wind chill = %.4f%n", w);
        sc.close();
    }
}
