public class DigitSumReducer {

    public static int sum(int a) {
        int sum = 0;
        while (a > 0) {
            int n = a % 10;
            sum += n;
            a = a / 10;
        }
        return sum;
    }

    public static void main(String[] args) {
        int a = 12345;
        int total = sum(a);
        int result = 0;
        if (total > 9) {
            result = sum(total);
            System.out.println(result);
        } else {
            System.out.println(total);
        }
    }
}
