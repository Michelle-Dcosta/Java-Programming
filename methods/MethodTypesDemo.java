public class MethodTypesDemo {
    public static void hai() { // no argument method
        System.out.println("Hai");
    }

    public static int addTwo(int a, int b) {
        int c = a + b;
        System.out.println(c);
        return c;
    }

    public static int addThree(int a, int b, int c) {
        int d = a + b + c;
        System.out.println(d);
        return d;
    }

    public static void main(String[] args) {
        System.out.println("main method");
        hai(); // method chaining
        int a = addTwo(10, 20);
        int b = addThree(10, 20, 30);
        int result = a + b;
        System.out.println(result);
        System.out.println("main method");
    }
}
