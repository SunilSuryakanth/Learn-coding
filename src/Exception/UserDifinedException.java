package Exception;

import java.util.Scanner;

class InvalidAgeException extends Exception {
    InvalidAgeException(String msg) {
        System.out.println(msg);
    }
}
public class UserDifinedException {
    public static void vote(int age) throws InvalidAgeException{
        if(age < 18) {
            throw new InvalidAgeException("Not eligible for vote");
        } else {
            System.out.println("Eligible for vote");
        }
    }
    public static void main(String[] args)  {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the age number which you want to check: ");
            int age = sc.nextInt();
            vote(age);
        }catch (Exception e) {
            System.out.println(e);
        }
    }
}
