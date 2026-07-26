public class StudentBasic {
    String name;
    int moNo;

    public void studentDetails() {
        System.out.println("name:" + name);
        System.out.println("moNo:" + moNo);
    }

    public static void main(String[] args) {
        StudentBasic s1 = new StudentBasic();
        s1.name = "hero";
        s1.moNo = 123;
        System.out.println(s1.name);
        System.out.println(s1.moNo);
        System.out.println("-------");

        StudentBasic s2 = new StudentBasic();
        s2.name = "heroine";
        s2.moNo = 222;
        System.out.println(s2.name);
        System.out.println(s2.moNo);
        System.out.println("-------");
    }
}
