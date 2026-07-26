import java.util.ArrayList;

public class StudentMain {
    public static void main(String[] args) {
        ArrayList<Student> listOfStudents = new ArrayList<Student>();
        listOfStudents.add(new Student(1, "N1", 10));
        listOfStudents.add(new Student(2, "N5", 6));
        listOfStudents.add(new Student(3, "N4", 9));
        listOfStudents.add(new Student(4, "N2", 7));
        listOfStudents.add(new Student(5, "N3", 8.5));
        listOfStudents.add(new Student(6, "N6", 6.9));

        listOfStudents.forEach(s -> System.out.println("ALVAS" + s));

        listOfStudents.forEach(s -> {
            if (s.getCgpa() > 7)
                System.out.println(s.getName() + ": " + s.getCgpa() + ": ELIGIBLE");
        });

        listOfStudents.removeIf(s -> s.getCgpa() <= 7);
        System.out.println("Placement Eligibility List ::\n" + listOfStudents);
    }
}
