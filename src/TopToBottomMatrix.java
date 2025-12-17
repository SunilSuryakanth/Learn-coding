import java.util.Scanner;

public class TopToBottomMatrix {
    public static void main(String[] args) {
        int arr[][] = new int[2][2];
        int i,j;
        Scanner sc = new Scanner(System.in);
        for (i=0; i<2; i++) {
            for (j=0; j<2; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("Printing matrix normally");
        for (i=0; i<2; i++) {
            for (j = 0; j < 2; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Now printing top to bottum: ");

        for (i=1; i>=0; i--) {
            for (j=0; j<2; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
