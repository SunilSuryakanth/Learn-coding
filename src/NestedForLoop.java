import java.util.Scanner;

public class NestedForLoop {
    public static void main(String[] args) {
        int i,j,n;
        System.out.print("Enter the n number: ");
        Scanner sc = new Scanner(System.in);
        n=sc.nextInt();

        for (i=1; i<=n; i++) { // for rows
            for (j = 1; j <= n; j++) { // for columns
                System.out.print("* ");
            }
            System.out.println(); // when print 5star with j in columns for next line we use this sout
        }
    }
}
