public class Student {
    private int usn;
    private String name;
    private double cgpa;

    public Student(int usn, String name, double cgpa) {
        super();
        this.usn = usn;
        this.name = name;
        this.cgpa = cgpa;
    }

    public int getUsn() {
        return usn;
    }

    public void setUsn(int usn) {
        this.usn = usn;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getCgpa() {
        return cgpa;
    }

    public void setCgpa(double cgpa) {
        this.cgpa = cgpa;
    }

    @Override
    public String toString() {
        return "\nUSN=" + usn + "\nName=" + name + "\nCGPA=" + cgpa + "\n";
    }
}
