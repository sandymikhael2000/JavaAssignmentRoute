//Question no 15:
package practiceJava;
import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListExample {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter 4 values to add to the ArrayList:");
        for (int i = 0; i < 4; i++) {
            String value = scanner.nextLine();
            list.add(value);
        }

        System.out.println("Enter a value to remove from the ArrayList:");
        String valueToRemove = scanner.nextLine();
        list.remove(valueToRemove);

        System.out.println("The rest of values in the ArrayList:");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
        scanner.close();
    }
}