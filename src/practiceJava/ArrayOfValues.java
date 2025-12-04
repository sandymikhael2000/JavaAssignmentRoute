//Question no 13:
package practiceJava;
public class ArrayOfValues {
    public static void main(String[] args) {
        int[] array= {1, 2, 3, 4, 5, 6,7};
        System.out.println("The size of array: " + array.length);

        System.out.print("The values in the array: ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
    }
}
