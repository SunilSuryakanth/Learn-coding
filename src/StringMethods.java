public class StringMethods {
    public static void main(String[] args) {
        String a = "ANJUU";
        String s = "sunil";

        System.out.println(a.toLowerCase());
        System.out.println(s.toUpperCase());

        System.out.println(s.concat(a));
        System.out.println(a.length());

        String k  = "    koule    ";
        System.out.println(k.trim());
        String e = "";
        System.out.println(e.isEmpty());

        System.out.println(a.charAt(2));
        System.out.println(a.indexOf('U'));

        System.out.println(a.equals(s));
        System.out.println(a.replace('U','I'));

    }
}
