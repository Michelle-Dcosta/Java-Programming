package oop.inheritance;

public class ChildB extends ParentA {
    ChildB() {
        // Java implicitly calls super() here since ParentA has a no-arg constructor
        System.out.println("begin B");
    }

    public static void main(String[] args) {
        ChildB ob = new ChildB();
    }
}
