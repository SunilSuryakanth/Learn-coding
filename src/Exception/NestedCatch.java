package Exception;

import java.lang.NullPointerException;

public class NestedCatch {
    public static void main(String[] args) {
        int a,b,c;
        try {
            a=3;b=0; c=a/b;
            System.out.println(c);
        }catch (Exception e) {
            System.out.println(e);
            try {
                String str = "SUNIL";
                System.out.println(str.toLowerCase());
            } catch (NullPointerException n) {
                System.out.println("Null can't be casted");
            }
            System.out.println("Thread ended safely");
        }
    }
}
