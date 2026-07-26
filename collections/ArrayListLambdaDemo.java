import java.util.ArrayList;
import java.util.function.Consumer;

public class ArrayListLambdaDemo {
    public static void main(String[] args) {
        ArrayList<Integer> listOfMarks = new ArrayList<Integer>();
        listOfMarks.add(30);
        listOfMarks.add(10);
        listOfMarks.add(20);
        listOfMarks.add(40);
        listOfMarks.add(60);
        listOfMarks.add(50);

        System.out.println("List Of Marks ::\n" + listOfMarks);

        /*
         * interface Consumer<T> {
         *     void accept(T t);
         * }
         */
        Consumer<Integer> consumer = (i) -> {
            if (i > 30)
                System.out.print("Pass, ");
            else
                System.out.print("Fail, ");
        };
        listOfMarks.forEach(consumer);
        System.out.println();

        /*
         * interface Predicate<T> {
         *     boolean test(T t);
         * }
         */
        listOfMarks.removeIf(value -> value <= 30);
        System.out.println("List Of Marks ::\n" + listOfMarks);
    }
}
