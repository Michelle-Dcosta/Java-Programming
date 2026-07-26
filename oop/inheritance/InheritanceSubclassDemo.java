package oop.inheritance;

public class InheritanceSubclassDemo extends InheritanceBase {
    static int b = 20;
    int d = 40;

    public static void main(String[] args) {
        System.out.println(a); // inherited static field
        System.out.println(b);
        InheritanceSubclassDemo ob = new InheritanceSubclassDemo();
        System.out.println(ob.d);
        System.out.println(ob.c); // inherited instance field
    }
}
