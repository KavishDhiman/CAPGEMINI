import java.util.*;


/*public class Main {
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
}*/
//Question 2

/*public class Main {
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
}*/

//Question 3

/*public class Main {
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
}*/

//Qestion 4

/*import java.util.*;

public class Main{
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

*/

//Question 5
/*import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to find prime factors: ");
        int N = sc.nextInt();

        System.out.println("Prime factors of " + N + " are:");

        for (int i = 2; i * i <= N; i++) {
            while (N % i == 0) {
                System.out.print(i + " ");
                N /= i;
            }
        }

        if (N > 1) {
            System.out.print(N);
        }
    }
}

question 6
 */

/*
import java.util.*;
public class Main {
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

QUestion 7
*/
/*
public class Main {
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
*/
//question 8
/*
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to check if it is even or odd");
        int num = sc.nextInt();
        if(num%2==0){
            System.out.println("the number  is even ");

        }else{
            System.out.println(" the number is odd");
        }
    }
}
Question 9
 */
/*
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an alphabet: ");
        char ch = sc.next().charAt(0);

        ch = Character.toLowerCase(ch);

        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
            System.out.println(ch + " is a Vowel");
        } else if (ch >= 'a' && ch <= 'z') {
            System.out.println(ch + " is a Consonant");
        } else {
            System.out.println("Invalid input! Please enter an alphabet.");
        }
    }
}
question 10
*/
/*
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter three numbers");
        int a  = sc.nextInt();
        int b  = sc.nextInt();
        int c = sc.nextInt();
        if(a>b && a>c){
            System.out.println("A is largest");
        } else if (b>a && b>c) {
            System.out.println("b is largest");
        }else {
            System.out.println("c is largest");
        }
    }
}
*/

/*
Question 11


import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows(M): ");
        int m = sc.nextInt();
        System.out.println("Enter the number of columns(n): ");
        int n = sc.nextInt();
        int arr[][] = new int[m][n];
        System.out.println("Enter M+N numbers");
        for(int i=0;i<m;i++){
            for (int j=0;j<n;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}
*/
/*
question 12

public class Main {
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
                for (int k=j+1;k<n;j++){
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

 */
