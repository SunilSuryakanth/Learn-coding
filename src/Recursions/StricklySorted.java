package Recursions;

public class StricklySorted {
    public static boolean sortedArray(int arr[], int index) {
        if (index == arr.length-1) {
            return true;
        }
        if (arr[index] < arr[index+1]) {
            return sortedArray(arr,index+1);
        } else {
            return false;
        }
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4};
        System.out.println(sortedArray(arr,0));
    }
}
