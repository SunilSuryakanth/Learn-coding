package Exception;

public class NullPointerException {
    public static void main(String[] args) {
        String str = null;
        String str1 = "anju";
        try {
            System.out.println(str1.toUpperCase());
            System.out.println(str.toLowerCase());
        } catch (java.lang.NullPointerException n) {
            System.out.println(n);
            System.out.println("Null cant be casted");
        }
    }
}
