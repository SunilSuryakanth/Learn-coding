import java.util.Scanner;

/* Eligible for vote or not
input age >=18 eligible
input age <18 not eligible
 */

public class EligibleVote {
    public static void main(String[] args) {
        int age; String eligibility;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the age of the person: ");
        age = sc.nextInt();
        if (age>=18) { // this is with if else statement
            System.out.println("Eligible");
        } else {
            System.out.println("Not Eligible");
        }
        eligibility = (age>=18) ? "Eligible" : "Not Eligible"; // this is ternary method
        System.out.println(eligibility);

    }

}
