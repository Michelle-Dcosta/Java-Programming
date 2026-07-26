import java.util.ArrayList;

@SuppressWarnings({ "unchecked", "rawtypes" })
public class ArrayListDemo {
    public static void main(String[] args) {
        // regular array
        int[] arrayOfValues = { 30, 10, 20 };

        ArrayList listOfValues = new ArrayList();
        System.out.println("Number of elements :: " + listOfValues.size()); // 0

        // create operation :: adding values to list
        listOfValues.add(30);
        listOfValues.add(10);
        listOfValues.add(20);
        System.out.println("Number of elements :: " + listOfValues.size());

        // read operation
        System.out.println("\nValues ::\n" + listOfValues);

        // update
        listOfValues.set(1, 300);
        System.out.println("\nUpdated Values ::\n" + listOfValues);

        // create operation :: adding dissimilar elements
        listOfValues.add("Ganesh");
        listOfValues.add(14.3);
        listOfValues.add(null);
        listOfValues.add(30);
        listOfValues.add("Ganesh");
        System.out.println("Number of elements :: " + listOfValues.size());

        // read operation
        System.out.println("\nValues ::\n" + listOfValues);

        // update
        listOfValues.set(1, 300);
        System.out.println("\nUpdated Values ::\n" + listOfValues);
    }
}
