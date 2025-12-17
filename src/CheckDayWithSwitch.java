/* Enter Code of Day and print Name of a day
   input cod (0-6) */

import java.util.Scanner;

public class CheckDayWithSwitch {
    public static void main(String[] args) {
        int checkDay;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the day which you want to check: ");
        checkDay = sc.nextInt(); //1  3 33

        switch (checkDay) { //Monday,Wednesday,Invalid day input
            case 0: System.out.println("Sunday");
                break;
            case 1: System.out.println("Monday");
                break;
            case 2: System.out.println("Tuesday");
                break;
            case 3: System.out.println("Wednesday");
                break;
            case 4: System.out.println("Thrusday");
                break;
            case 5: System.out.println("Friday");
                break;
            case 6: System.out.println("Saturday");
                break;
            default: System.out.println("Invalid day input");
        }
    }
}
