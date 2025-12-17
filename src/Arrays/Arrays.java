package Arrays;

public class Arrays {
    public static void main(String[] args) {
        int arr[] = new int[3];
        arr[0] = 5;
        arr[1] = 4;
        arr[2] = 3;
        //with for loop
        for (int i=0; i<arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        //with for each loop
        System.out.println(); // for new line
        for (int a : arr) {
            System.out.print(a + " ");
        }
        System.out.println();
        int arr2[] = {1,3,4,5 ,6};
        //with for loop
        for (int i=0; i<arr2.length; i++) {
            System.out.print(arr2[i] + " ");
        }
        //with for each loop
        System.out.println();
        for (int a2 : arr2) {
            System.out.print(a2 + " ");
        }

    }
}
