public class ConstructorChainingDemo {
    ConstructorChainingDemo() {
        this(1.1);
        System.out.print(" ALVAS");
    }

    ConstructorChainingDemo(double c) {
        this('I');
        System.out.print(" from");
    }

    ConstructorChainingDemo(char a) {
        this("abc");
        System.out.print("Iam");
    }

    ConstructorChainingDemo(String a) {
        this(1);
        System.out.println(" Tia");
    }

    ConstructorChainingDemo(int c) {
        System.out.print("Iam");
    }

    public static void main(String[] args) {
        ConstructorChainingDemo a = new ConstructorChainingDemo();
    }
}
