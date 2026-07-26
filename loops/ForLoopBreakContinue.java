public class ForLoopBreakContinue {
    public static void main(String[] args) {
        System.out.println("--To stop an iteration--");
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
            if (i == 5)
                break;
        }
        System.out.println("--To skip an iteration--");
        for (int i = 1; i <= 10; i++) {
            if (i == 5)
                continue;
            System.out.println(i);
        }
    }
}
