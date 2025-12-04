//Question no 6:
package practiceJava;
import java.util.Scanner;
public class UserInputCheckNumEvenOrOdd {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter the number that you want to check: ");
        int numToCheck=scanner.nextInt();
            if (numToCheck%2==0){
                System.out.println("The num is even");
            }
            else {
                System.out.println("The num is odd");
                scanner.close();
        }
    }
}
