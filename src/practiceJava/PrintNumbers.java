//Question no 11

package practiceJava;
public class PrintNumbers {
    public static void main(String[] args) {
        System.out.println("The numbers are : ");
        printNumbers(1);
    }

    public static void printNumbers(int num) {
        if (num <= 10) {
            System.out.print(num+" ");
            printNumbers(num + 1);
        }
    }
}
