public class WhileLoopEvenSum {
    public static void main(String[] args) {
        int s = 1;
        int d = 5;
        int sum = 0;
        int count = 0;
        while (s <= d) {
            if (s % 2 == 0) {
                System.out.println(s + " ");
                sum += s;
                count++;
            }
            s++;
        }
        System.out.println("Sum of even numbers is:" + sum);
        System.out.println("Count of even numbers is:" + count);
    }
}
