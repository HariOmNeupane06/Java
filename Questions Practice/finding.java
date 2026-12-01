/*
Write a Java program to:
- Create an array of 10 integers.
- Find the largest and smallest elements.
- Display both values.

*/

import java.util.Scanner;

public class finding {
    public static void main(String[] args) {
        
        int[] arrays = new int[10];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < arrays.length; i++) {
            System.out.print("Enter the element " + (i + 1) +":");
            arrays[i] = sc.nextInt();
        }
        int largest = arrays[0];
        int smallest = arrays[0];
        for (int i = 0; i < arrays.length; i++) {
            if (arrays[i] > largest) {
                largest = arrays[i];
            }
            if (arrays[i] <= 0) {
                smallest = arrays[i];
            }
        }
        System.out.println("the Largest number is: " + largest);
        System.out.println("the smallest number is: " + smallest);
    }
}