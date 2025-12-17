package Patterns;

public class Pattern8 {
    public static void main(String[] args) {
        int n=5,i,j;
        for (i=1; i<=n; i++) {
            for (j=i; j<n; j++) {
                System.out.print(" ");
            }
            for (j=1; j<=i*2-1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
