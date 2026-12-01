/*
Write a Java program to:
- Create an array containing duplicate values.
- Remove duplicate elements.
- Print the array containing only unique values.
*/

import java.util.Scanner;

public class duplicate_Values {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int ars[] = new int[10];

        for (int i = 0; i < ars.length; i++) {
            System.out.println("Enter dups " + (i + 1) + ": ");
            ars[i] = sc.nextInt();
        }

        for(int i = 0; i<ars.length; i++){
            boolean dups = false;

            for(int j = 0; j < i; j++){
                if(ars[i] == ars[j]){
                    dups = true;
                    break;
                }
            }
            
            if(!dups){
                System.out.println(ars[i]+" ");
            }
        }

    }
}
