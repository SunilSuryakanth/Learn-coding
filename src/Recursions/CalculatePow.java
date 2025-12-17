package Recursions;

public class CalculatePow {
    static int calcPow(int x, int n) {
        if ( x == 0 ) {
            return 0;
        }
        if (n == 0 ) {
            return 1;
        }
        return x * calcPow(x, n-1);
    }
    public static void main(String[] args) {
        System.out.println(calcPow(2,3));
    }
}
