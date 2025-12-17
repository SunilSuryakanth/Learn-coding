package PracticePackage;
import java.util.Scanner;

public class ASPractice {

}
class newKeyArray {
    public static void main(String[] args) {
        int arr[] = new int[5];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the array elements: ");
        for (int i=0; i<arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Printing with for loop: ");
        for (int i=0; i<arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println("\nNow printing with for each loop: ");
        for (int a : arr) {
            System.out.print(a + " ");
        }
    }
}
class s {
    public static void main(String[] args) {
        System.out.println("G");
    }
}