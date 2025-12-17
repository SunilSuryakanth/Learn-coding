package Recursions;

import java.util.Scanner;

public class SumOfNaturalNum {
    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int result = sumOfNNumber(n);
        System.out.println(result);


    }
    static  int sumOfNNumber(int n) {
        if (n > 0) {
            return n + sumOfNNumber(n-1);
        } else return 0;
    }
}
