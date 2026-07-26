public class MethodOverloadingDemo {
    // Method overloading: same method name, different parameters (length or type)

    public static void hai() {
        System.out.println("Hai");
    }

    public static int add(int a, int b) {
        int c = a + b;
        System.out.println(c);
        return c;
    }

    public static int add(int a, int b, int c) {
        int d = a + b + c;
        System.out.println(d);
        return d;
    }

    public static void main(String[] args) {
        hai(); // method chaining
        int a = add(10, 20);
        int b = add(10, 20, 30);
        int result = a + b;
        System.out.println(result);
    }
}
