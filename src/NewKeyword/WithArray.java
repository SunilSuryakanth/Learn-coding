package NewKeyword;

import java.util.Scanner;

public class WithArray {
    public static void main(String[] args) {
        int size;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of an array: ");
        size = sc.nextInt();
        int array[] = new int[size];
        System.out.println("Enter array elements: ");
        for (int i=0; i< array.length; i++) {
            array[i] = sc.nextInt();
        }
        System.out.println("Printing array elements with for loop: ");
        for (int i=0; i<array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println("\nPrinting array elements with for each loop: ");
        for (int a : array) {
            System.out.print(a + " ");
        }
    }
}