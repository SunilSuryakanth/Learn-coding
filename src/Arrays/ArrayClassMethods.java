package Arrays;
import java.util.Arrays;
import java.util.Scanner;

/* Sort Equals copyOf
   SortedWithArrayClass
 Arrays.sort  */
public class ArrayClassMethods {
     public static void main(String[] args) {
         int arr[] = new int[4];
         Scanner sc = new Scanner(System.in);
         System.out.println("Enter the array elements: ");
         for (int i = 0; i < arr.length; i++) {
             arr[i] = sc.nextInt();
         }
         Arrays.sort(arr);
         System.out.println("Printing array in sorted order with Sort Method: ");
         for (int i = 0; i < arr.length; i++) {
             System.out.print(arr[i] + " ");
         }
     }
}
