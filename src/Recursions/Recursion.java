package Recursions;

public class Recursion {
    public static void main(String[] args) {
        int a = sum(10);
        System.out.println("First Natural number is: " + a);
    }
    static int sum(int num) {
        if (num>0) {
           return num+ sum(num-1);
        } else {
            return 0;
        }
    }
}
