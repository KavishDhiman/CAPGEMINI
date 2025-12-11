import java.util.*;

public class Q2_LeapYear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the year :");
        int year = sc.nextInt();
        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)){
            System.out.println("It is leap year");
        }else{
            System.out.print("NOT Leap year");
        }
    }
}