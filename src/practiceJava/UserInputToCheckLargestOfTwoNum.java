//Question no 7:
package practiceJava;
import java.util.Scanner;
public class UserInputToCheckLargestOfTwoNum {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        System.out.println("Enter the first number : ");
        int firstNum=scanner.nextInt();
        System.out.println("Enter the Second number : ");
        int secondNum=scanner.nextInt();
        if(firstNum>secondNum){
            System.out.println("The first number is the largest");
        }
        else {
            System.out.println("The second number is the largest");
        }
        scanner.close();

    }

}
