package Arrays;

import java.util.Scanner;

/*Search Array elements:
  a[5] = 10 20 30 40 50
  search item = 20 ---> Item found
  search item = 33 ---> Item not found
 */
public class SearchArrayElements {
    public static void main(String[] args) {
        int size,search,count=0;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of an array: ");
        size = sc.nextInt();

        int arr[] = new int[size];
        System.out.println("Enter array elements: ");
        for (int i=0; i<size; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Printing array elements: ");
        for (int i=0; i<size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.print("\nEnter the element which you want to search: ");
        search = sc.nextInt();
        for (int i=0; i<size; i++) {
            if (search == arr[i]) {
                count++;
            }
        }
        if (count >0) {
            System.out.println("Item found " + count + " times");
        } else {
            System.out.println("Item not Found");
        }
    }
}
