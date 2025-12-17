package Arrays;

import java.util.Scanner;

/* Insert element in array
   arr[4] = 34 353 53 53
   Location = 2, item = 100
   arr[4+1] = 34 353 100 53 53 */
public class InsertElement {
    public static void main(String[] args) {
        int size,location,item;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of an array: ");
        size = sc.nextInt();
        int arr[] = new int[size+1];

        System.out.println("Input array elements: ");
        for (int i=0; i<size; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter location of array witch you add: ");
        location = sc.nextInt();
        System.out.print("Enter item witch you want to add: ");
        item = sc.nextInt();
        //for clearing space
        for (int i=size; i>location; i--) {
           arr[i] = arr[i-1];
        }
        arr[location] = item;
        size++;
        for (int i=0; i<size; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
