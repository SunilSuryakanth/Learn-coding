import java.util.Scanner;
/* Write a program to check divisible by the number
input number = 10 ---> not divisible by n= 4;
input number = 12 ---> divisible by n = 3;  */

public class CheckDivisible {
    public static void main(String[] args) {
        int dividingNum,divisibleNum;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number which you want to check divisible or not: ");
        dividingNum = sc.nextInt(); // 12, 10
        System.out.print("Enter the n number which you want to be divide by: ");
        divisibleNum = sc.nextInt(); // 3, 4

        if (dividingNum% divisibleNum == 0) { //divisible , not divisible
            System.out.println("Number is divisible by: " + divisibleNum);
        } else {
            System.out.println("Number is not divisible by: " + divisibleNum);
        }
    }
}
