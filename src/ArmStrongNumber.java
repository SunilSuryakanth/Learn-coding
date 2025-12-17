        /*Armstrong number Program
        input number 153 ---> (1*1*1 + 5*5*5 + 3*3*3 = 153);
         */

        import java.util.Scanner;

        public class ArmStrongNumber {
    public static void main(String[] args) {
        int number,armStrong= 0,compare,reminder;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number which you want to see armstrong or not: ");
        number = sc.nextInt();
        compare = number;

        while (number>0) {
            reminder = number%10;
            armStrong = (reminder*reminder*reminder) + armStrong;
            number = number/10;
        }
        System.out.println(armStrong);
        if (compare == armStrong) {
            System.out.println("Number is Armstrong");
        } else {
            System.out.println("Number is not Armstrong");
        }
    }
}
