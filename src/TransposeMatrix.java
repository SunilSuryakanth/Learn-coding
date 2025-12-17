import java.util.Scanner;

public class TransposeMatrix {
    public static void main(String[] args) {
        int arr[][] = new int[2][2],i,j;
        System.out.println("Enter array elements: ");
        Scanner sc = new Scanner(System.in);
        for (i=0; i<2; i++) {
            for (j=0; j<2; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("printing matrix: ");
        for (i=0; i<2; i++) {
            for (j=0; j<2; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Printing transpose array matrix: ");
        for (i=0; i<2; i++) {
            for (j=0; j<2; j++) {
                System.out.print(arr[j][i] + " ");
            }
            System.out.println();
        }
    }
}
