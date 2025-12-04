//Question no 17:
package practiceJava;
import java.util.Scanner;
public class PersonalInfo {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter the name :");
        String name=scanner.nextLine();
        System.out.println("Enter the age  :");
        int age =scanner.nextInt();
        System.out.println("Enter the salary :");
        int salary =scanner.nextInt();
        System.out.println("Name:"+name+"|"+"Age:"+age+"|"+"Salary:"+salary);

    }
}
