import java.util.Scanner;

/* Prime number between two number;
 input first number 10
 input second number 20;
 output 11 13 17 19
  */
public class PrimeNumberBtTwoNumber {
     public static void main(String[] args) {
         int num1, num2, i, j;
         Scanner sc = new Scanner(System.in);
         System.out.print("Enter the number1: ");
         num1 = sc.nextInt();
         System.out.print("Enter the number2: ");
         num2 = sc.nextInt();

         for (i = num1; i <= num2; i++) {
             for (j = 2; j <= i; j++) { // starting with2 coz 2 is the smallest prime number;
                 if (i % j == 0)
                     break;
                 }
                 if (i == j)
                     System.out.print(j + " ");
                 }
             }
         }
