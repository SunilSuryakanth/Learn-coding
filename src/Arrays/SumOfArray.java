package Arrays;
/* Find sum of An Array Elements */
public class SumOfArray {
    public static void main(String[] args) {
        int a[] = {1,23,4, 5}, sum=0;
        System.out.print("Printing array elements: ");
        for (int arr : a) {
            System.out.print(arr + " ");
            sum = sum + arr;
        }
        System.out.print("\nSum of an array is: " + sum);
    }
}
