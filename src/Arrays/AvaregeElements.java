package Arrays;

/* Find avarage of an element
int arr[5] = 10 20 30 40 50
int avg = (10+20+30+40+50)/arr.length
 */

public class AvaregeElements {
    public static void main(String[] args) {
        int arr[] = {10,20,30,40,50};
        int sum=0,sum2=0; double average;
        System.out.print("Printing array elements with for each loop: ");
        //for each loop
        for (int a : arr) {
            System.out.print(a + " ");
            sum = sum + a;
        }
        System.out.println("\nSum of an array is: " + sum);
        average = sum/arr.length;
        System.out.println("Avarage of an array is: " + average);

        System.out.print("Printing array elements with for loop: ");
        //for loop
        for (int i=0; i<arr.length; i++) {
            System.out.print(arr[i] + " ");
            sum2 = sum2 + arr[i];
        }
        System.out.println("\nsum2 of an array is: " + sum2);
        average = sum2/arr.length;
        System.out.println("Avarage of an array is: " + average);
    }
}
