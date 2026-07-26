import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter first number:");
        int a = s.nextInt();
        System.out.print("Enter next number:");
        int b = s.nextInt();
        int i = 1;
        int c = 0;
        System.out.print("The fibonacci series is:" + a + " " + b);
        while (i <= 10) {
            c = a + b;
            System.out.print(" " + c);
            a = b;
            b = c;
            i++;
        }
        s.close();
    }
}
