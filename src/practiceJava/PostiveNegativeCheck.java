//Question no 9:
package practiceJava;
import java.util.Scanner;
public class PostiveNegativeCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the numbet to check : ");
        int numToCheck = scanner.nextInt();
        if (numToCheck > 0) {
            System.out.println("The number is positive");
        } else if (numToCheck < 0) {
            System.out.println("The number is negative");
        }else {
            System.out.println("The number is zero");
        }
    }
}
