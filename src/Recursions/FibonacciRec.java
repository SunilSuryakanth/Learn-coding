package Recursions;

public class FibonacciRec {
    static void printFib(int a, int b, int n) {
        if (n== 0) {
            return;
        }
        System.out.print(a + " ");
        int c = a+b;
        printFib(b,c,n-1);
    }
    public static void main(String[] args) {

        printFib(0,1, 7);
    }
}
