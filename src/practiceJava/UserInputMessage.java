// Question no 2:
package practiceJava;
import java.util.Scanner;
public class UserInputMessage {
    public static void main(String[] args) {
            Scanner scanner =new Scanner(System.in);
            System.out.println("Enter the your text : ");
            String Text =scanner.nextLine();
            System.out.println(Text);
            scanner.close();
    }
}
