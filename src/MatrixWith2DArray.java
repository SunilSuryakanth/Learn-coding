import java.util.Scanner;

public class MatrixWith2DArray {
    public static void main(String[] args) {
        int arr[][] = new int[2][2];
        int i, j,sum=0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Inputing elements: ");
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 2; j++) {
                arr[i][j] = sc.nextInt();
            }
            }
        for (i = 0; i < 2; i++) {
            for (j = 0; j < 2; j++) {
                System.out.print(arr[i][j] + " ");
                sum = sum + arr[i][j];
            }
            System.out.println();
        }
        System.out.println("Sum is " + sum);
       }
    }