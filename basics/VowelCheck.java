import java.util.Scanner;

public class VowelCheck {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a character:");
        char a = s.next().charAt(0);
        switch (a) {
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
            case 'A':
            case 'E':
            case 'I':
            case 'O':
            case 'U':
                System.out.print(a + " is a vowel");
                break;
            default:
                System.out.print(a + " is not a vowel");
        }
        s.close();
    }
}
