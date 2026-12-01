
/*
Write a Java program to:
- Create an integer array of 5 elements.
- Take input from the user.
- Calculate and print the sum of all elements
*/
import java.util.Scanner;

public class SumElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int sum = 0;
        int[] elements_array = new int[5];
        for (int i = 0; i < elements_array.length; i++) {
            System.out.print("Enter the elements " + (i + 1) + ": ");
            elements_array[i] = sc.nextInt();
        }

        // calculate sum
        for (int i = 0; i < elements_array.length; i++) {
            sum += elements_array[i];
        }
        System.out.println("Sum of all element is: " + sum);

    }
}
