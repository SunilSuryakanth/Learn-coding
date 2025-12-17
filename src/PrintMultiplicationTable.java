import java.util.Scanner;

/* Print multiplication table

9*1 = 9
9*2 = 18
9*3 = 27
9*4 = 36
9*5 = 45
9*6 = 54
9*7 = 63
9*8 = 72
9*9 = 81
9*10 = 90

 */

public class PrintMultiplicationTable {
    public static void main(String[] args) {
        int number;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number which you want the table: ");
        number = sc.nextInt();

        for (int i=1; i<=10; i++) {
            System.out.println(number + "*" + i + "=" + (number*i));
        }
    }
}
