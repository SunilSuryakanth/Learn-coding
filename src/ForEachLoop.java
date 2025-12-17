public class ForEachLoop {
    public static void main(String[] args) {
              //For each loop
        int arr[] = {1, 2, 3, 4, 5};
        for(int a : arr) {
            System.out.print(a + " ");
        }
        System.out.println();
              //For loop
        for (int i=0; i<arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
