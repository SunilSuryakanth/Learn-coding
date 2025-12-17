public class sumOfArray {
    public static void main(String[] args) {
        int arr[] = {3,5,3,53,53,5};
        int n = 6;
        System.out.println(sumOfArray(arr,n));
    }
    static int sumOfArray(int arr[], int n) {
        if (n <=0 ) {
            return 0;
        } else {
            return sumOfArray(arr, n-1) + arr[n-1];
        }
    }
}
