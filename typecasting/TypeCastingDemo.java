public class TypeCastingDemo {
    public static void main(String[] args) {
        char c = 'a';
        int a = c; // implicit widening
        double d = a;
        System.out.println(c);
        System.out.println(a);
        System.out.println(d);

        double d1 = 100.1;
        int a1 = (int) d1; // explicit narrowing
        char c1 = (char) a1;
        System.out.println(d1);
        System.out.println(a1);
        System.out.println(c1);
    }
}
