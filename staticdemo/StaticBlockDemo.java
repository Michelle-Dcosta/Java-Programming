public class StaticBlockDemo {
    static {
        System.out.println("Hai method begin-1");
    }

    static {
        System.out.println("Hai method begin-2");
    }

    public static void main(String[] args) {
        System.out.println("main method begin");
        System.out.println("main method end");
    }
}
