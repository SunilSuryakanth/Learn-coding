import java.util.Scanner;
    /* input salary <=10000 ---> No Tax
       input salary > 10000 && <=100000 ---> 10% Tax
       input salary ---> 20% Tax
     */

public class TaxCalculator {
    public static void main(String[] args) {
        int salary;
        double tax;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the salary of the employ: ");
        salary = sc.nextInt();

        if (salary <= 10000) {
            System.out.println("No Tax");
        } else if (salary > 10000 && salary <= 100000) {
            tax = salary * 0.10;
            System.out.println("Tax of " + salary + " is: " + tax );
        } else {
            tax = salary * 0.20;
            System.out.println("Tax of " + salary + "is:" + tax );
        }
    }
}
