package Recursions;

public class TwoOfHanoi {
    // rules
    // only one disk transferred in 1 step
    // smaller disk are always kept on top of larger disks
    public  static void towerOfHanoi(int n, String  source,String  helper,String  destination ) {
        if (n == 1) {
            System.out.println("Transfer dist " + n + " from " + source + " to " + destination);
            return;
        }
        towerOfHanoi(n-1, source, destination , helper);
        System.out.println("Transfer dist " + n + " from " + source + " to " + destination);
        towerOfHanoi(n-1, helper , source, destination);

    }
    public static void main(String[] args) {
        int n=4;
        towerOfHanoi(n, "S", "H", "D");
    }
}
