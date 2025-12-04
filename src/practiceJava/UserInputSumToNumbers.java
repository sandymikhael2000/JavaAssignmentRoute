//Question no 4:
package practiceJava;
import java.util.Scanner;
public class UserInputSumToNumbers {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter the First Number Please : ");
        int num1=scanner.nextInt();
        System.out.println("Enter the Second Number Please : ");
        int num2=scanner.nextInt();
        int sum =num1+num2;
        System.out.println("The sum of the Two Number is : "+sum);
        scanner.close();
    }
}
