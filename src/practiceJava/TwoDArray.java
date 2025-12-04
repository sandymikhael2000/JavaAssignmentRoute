//Question no 14 :
package practiceJava;
public class TwoDArray {
    public static void main(String[] args) {
                int[][] array = {
                        {1,2,3},
                        {4,5,6},
                };
                System.out.println("Elements of the 2D array:");
                for (int i = 0; i < array.length; i++) {
                    for (int j = 0; j < array[i].length; j++)
                        System.out.print(array[i][j] + " ");
                    }
                }
            }

