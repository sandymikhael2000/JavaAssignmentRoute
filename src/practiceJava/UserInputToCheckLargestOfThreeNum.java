//Question no 8:
package practiceJava;
import java.util.Scanner;
public class UserInputToCheckLargestOfThreeNum {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        System.out.println("Enter the first number : ");
        int firstNum=scanner.nextInt();
        System.out.println("Enter the Second number : ");
        int secondNum=scanner.nextInt();
        System.out.println("Enter the Third number : ");
        int thirdNum=scanner.nextInt();
        if(firstNum>secondNum && firstNum>thirdNum){
            System.out.println("The first number  which  is"+ " "+ firstNum+" "+ "the largest");
        }
        else if (secondNum>firstNum&&secondNum>thirdNum) {
            System.out.println("The second number  which  is"+ " "+ secondNum+" " +"the largest");
        }
        else {
            System.out.println("The third number which is "+ " "+ thirdNum+" "+"is the largest");
        }
        scanner.close();
    }
}
