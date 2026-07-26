public class StudentConstructorOverload {
    String name;
    int moNo;
    char sec;

    StudentConstructorOverload(String name) {
        this.name = name;
    }

    StudentConstructorOverload(String name, int moNo) {
        this.name = name;
        this.moNo = moNo;
    }

    StudentConstructorOverload(String name, int moNo, char sec) {
        this.name = name;
        this.moNo = moNo;
        this.sec = sec;
    }

    public void studentDetails() {
        System.out.println("name:" + name);
        System.out.println("moNo:" + moNo);
        System.out.println("section:" + sec);
        System.out.println("_______________");
    }

    public static void main(String[] args) {
        StudentConstructorOverload a = new StudentConstructorOverload("hero");
        a.studentDetails();

        StudentConstructorOverload s1 = new StudentConstructorOverload("hero", 111);
        s1.studentDetails();

        StudentConstructorOverload s2 = new StudentConstructorOverload("heroine", 222, 'A');
        s2.studentDetails();
    }
}
