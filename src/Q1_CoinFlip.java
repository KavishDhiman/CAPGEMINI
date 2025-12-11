import java.util.*;

public class Q1_CoinFlip {
    public static void main(String[] args){
        System.out.println("enter the number of times the coin is to be flipped");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt() ;
        int heads =0;
        int tails =0;
        for (int i=0;i<num;i++){
            double rand= Math.random();
            if(rand <0.5){
                tails++;
            }else {
                heads++;
            }
        }
        double headPercent = (heads * 100.0) / num;
        double tailPercent = (tails * 100.0) / num;
        System.out.println("Heads Percentage: " + headPercent + "%");
        System.out.println("Tails Percentage: " + tailPercent + "%");
    }
}