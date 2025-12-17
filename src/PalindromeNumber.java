/* Palindrome number program
input number 121 ---> 1<-2->1 */

import java.util.Scanner;

public class PalindromeNumber {
    public static void main(String[] args) {
       int number,compare,reminder,reverse=0;
       Scanner sc = new Scanner(System.in);
       number = sc.nextInt();
       compare = number;

       while (number>0) {
           reminder = number%10;
           reverse =(reverse*10) + reminder;
           number = number/10;
       }
        System.out.println(reverse); // reversing the input number
       if (compare == reverse) {
           System.out.println("Palindrome");
       } else {
           System.out.println("Not Palindrome");
       }
    }
}
