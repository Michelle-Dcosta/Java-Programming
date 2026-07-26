package oop.encapsulation;

public class StudentUserDemo {
    public static void main(String[] args) {
        Students s1 = new Students();
        System.out.println(s1.getName());
        System.out.println(s1.getMoNo());
        System.out.println("____________");
        s1.setName("Kohli");
        s1.setMoNo(2234);
        System.out.println(s1.getName());
        System.out.println(s1.getMoNo());
    }
}
