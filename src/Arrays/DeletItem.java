package Arrays;
/* delete element in  array
   a[3] = 34 53 5
   Location = 1
   a[3-1] = 34 5 */

import java.util.Scanner;

public class DeletItem {
    public static void main(String[] args) {
        int size,location;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of an array: ");
        size = sc.nextInt();
        int arr[] = new int[size];

        System.out.println("Input array element: ");
        for (int i=0; i<size; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter location of array witch you want to delet");
        location = sc.nextInt();
        //for clearing space
        for (int i=location; i<size-1; i++) {
            arr[i] = arr[i+1];
            size--;
        }
        for (int i=0; i<size; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
