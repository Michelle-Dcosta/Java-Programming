import java.util.Scanner;

public class Greatest {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter 4 numbers: ");
        int a = s.nextInt();
        int b = s.nextInt();
        int c = s.nextInt();
        int d = s.nextInt();
        int result = (a > b && a > c && a > d) ? a
                : (b > c && b > d) ? b
                : (c > d) ? c : d;
        System.out.println("Greatest: " + result);
        s.close();
    }
}
