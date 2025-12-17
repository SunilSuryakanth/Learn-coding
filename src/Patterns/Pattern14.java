package Patterns;

public class Pattern14 {
    public static void main(String[] args) {
        char ch = 'E',i,j,count='A';
        for (i='A'; i<=ch; i++) {
            for (j='A'; j<=i; j++) {
                System.out.print(count +" ");
                count++;
            }
            System.out.println();
        }
    }
}
