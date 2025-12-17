import java.util.Scanner;

public class SimpleIf {
    public static void main(String[] args) {
        int age;
        System.out.print("Enter the age: ");
        Scanner sc = new Scanner(System.in);
        age = sc.nextInt();
        if (age>=18) {
            System.out.println("Eligible for vote");
        }
        System.out.println("Always run this statment coz of this is out of if ");
    }
}
