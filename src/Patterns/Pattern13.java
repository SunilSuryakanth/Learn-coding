package Patterns;

public class Pattern13 {
    public static void main(String[] args) {
        char ch='E',i,j;
        for (i='A'; i<=ch; i++) {
            for (j='A'; j<=i; j++) {
                System.out.print(i);
            }
            System.out.println();
        }
    }
}
