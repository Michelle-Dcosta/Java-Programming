import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int fact = 1;
        int a = 1;
        System.out.print("Enter a number:");
        int n = s.nextInt();
        while (n > a) {
            fact *= n--;
        }
        System.out.print("The factorial is:" + fact);
        s.close();
    }
}
