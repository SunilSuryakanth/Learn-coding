import java.util.Scanner;

public class MirrorMatrix {
    public static void main(String[] args) {
        int i,j ,arr[][] = new int[2][2];
        Scanner sc  = new Scanner(System.in);
        for (i=0; i<2; i++) {
            for (j=0; j<2; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("Printing matrix: ");
        for (i=0; i<2; i++) {
            for (j=0; j<2; j++) {
                System.out.print(arr[i][j] +" ");
            }
            System.out.println();
        }
        System.out.println("Printing mirror matrix: ");
        for (i=0; i<2; i++) {
            for (j=1; j>=0; j--) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
