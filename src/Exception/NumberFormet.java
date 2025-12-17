package Exception;

import java.lang.NullPointerException;

public class NumberFormet {
    public static void main(String[] args) {
        String str = "123";
        String str1 = "Sunil";
        try {
            int conStr = Integer.parseInt(str);
            System.out.println(conStr);
            int conStr1 = Integer.parseInt(str1);
            System.out.println(conStr1);

        } catch (NumberFormatException n) {
            System.out.println("String " +str1+ " can't be converted");
            System.out.println(n);
        }
        System.out.println("Thread ended normally");
    }
}
