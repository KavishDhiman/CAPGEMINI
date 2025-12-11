import java.util.*;

public class Q13_Distance {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter value of x");
        int x = sc.nextInt();
        System.out.println("enter value of y");
        int y = sc.nextInt();
        double dist=Math.sqrt(Math.pow(x,2)+Math.pow(y,2));
        System.out.println("The distance of X and Y from origin is :" + dist);
    }
}