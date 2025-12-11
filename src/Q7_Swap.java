import java.util.*;

public class Q7_Swap {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        System.out.println("Enter the numbers to swap:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int temp;
        System.out.println("After swap");
        temp=a;
        a=b;
        b=temp;
        System.out.println("a is "+a);
        System.out.println("b is "+b);
    }
}