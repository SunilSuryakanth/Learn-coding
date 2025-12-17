package Recursions;

public class XPowLogN {
    // x^log n = log2n = alpha;
    public static int calcPowLogN(int x, int n) {
        if (x == 0) {
            return 0;
        }
        if (n == 0) {
            return 1;
        } if (n % 2 ==0) {
            return calcPowLogN(x, n / 2) * calcPowLogN(x, n / 2);
        } else {
            return calcPowLogN(x, n / 2) * calcPowLogN(x, n / 2) * x;
        }
    }
    public static void main(String[] args) {
        System.out.println(calcPowLogN(2,5));
    }
}
