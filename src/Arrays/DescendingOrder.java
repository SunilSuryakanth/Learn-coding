package Arrays;
/* Sort array element in descending order
   a[5] = 34 56 23 2 23 ---> 56 34 23 23 2   */
public class DescendingOrder {
    public static void main(String[] args) {
        int arr[] = {34, 56, 23, 2, 23},temp;
        for (int i=0; i< arr.length; i++) {
            for (int j=i+1; j<arr.length; j++) {
                if (arr[i] < arr[j]) {
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
            System.out.print(arr[i] + " ");
        }
    }
}
