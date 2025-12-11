import java.util.*;

public class Q6_QuotientRemainder {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter the number to be divided:");
       int num= sc.nextInt();
       System.out.print("Enter the number to divide:");
       int div= sc.nextInt();

       int quot= num/div;
       int remainder=num%div;
       System.out.println("quotient is:"+quot);
       System.out.println("Remainder is :"+remainder);
    }
}