package Arrays;

public class DiffWaysToPrintArray {
    public static void main(String[] args) {
        int arr[] = new int[3];
        arr[0] = 3;
        arr[1] = 2;
        arr[2] = 1;
        //with normal
        System.out.println(arr[0]);
        System.out.println(arr[1]);
        System.out.println(arr[2]);
        //with for loop
        for (int i=0; i<arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        //with for each loop
        for (int a : arr) {
            System.out.print(a + " ");
        }
    }
}
