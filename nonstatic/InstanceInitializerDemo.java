public class InstanceInitializerDemo {
    {
        System.out.println("nsb block 1");
    }

    public static void main(String[] args) {
        System.out.println("begin");
        InstanceInitializerDemo ob1 = new InstanceInitializerDemo();
        System.out.println("end");
    }

    {
        System.out.println("nsb block 2");
    }
}
