//Question no 10
package practiceJava;
import java.util.Scanner;
public class UserInputSwapTwoNumbers {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        System.out.println("Enter the first number : ");
        int firstNum=scanner.nextInt();
        System.out.println("The first number before swapping is : "+firstNum);
        System.out.println("Enter the Second number : ");
        int secondNum=scanner.nextInt();
        System.out.println("The second number before swapping is : "+secondNum);
        int temp;
        temp=firstNum;
        firstNum=secondNum;
        secondNum=temp;
        System.out.println("_____________________________________________");
        System.out.println("The first number after swapping is :"+firstNum);
        System.out.println("The second number before swapping is : "+secondNum);
        scanner.close();
    }

}
