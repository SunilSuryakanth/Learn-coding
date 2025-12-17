import java.util.Scanner;

public class AdditionOf2Matrix {
    public static void main(String[] args) {
        int i,j;
        int arr[][] = new int[2][2];
        int arr2[][] = new int[2][2];
        int arr3[][] = new int[2][2];

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first matrix element: ");
        for (i=0; i<2; i++) {
            for (j=0; j<2; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.print("Enter second matrix element: ");
        for (i=0; i<2; i++) {
            for (j=0; j<2; j++) {
                arr2[i][j] = sc.nextInt();
            }
        }
        System.out.println("Printing first array matrix: ");
        for (i=0; i<2; i++) {
            for (j=0; j<2; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Printing second array matrix: ");
        for (i=0; i<2; i++) {
            for (j=0; j<2; j++) {
                System.out.print(arr2[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Printing addition array matrix: ");
        for (i=0; i<2; i++) {
            for (j=0; j<2; j++) {
                arr3[i][j] = arr[i][j] + arr2[i][j];
                System.out.print(arr3[i][j] + " ");
            }
            System.out.println();
        }
    }
}
