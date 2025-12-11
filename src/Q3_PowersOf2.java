import java.util.*;

public class Q3_PowersOf2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number till which you want powers ");
        int num = sc.nextInt();
        if (num>=31){
            System.out.print("Not possible:");
        }else {
            for (int i=0;i<num;i++){
                int power = (int) Math.pow(2,i);
                System.out.println(power);
            }
        }
    }
}