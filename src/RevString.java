public class RevString {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Sunil Anju");
        System.out.println(sb.reverse());

        // one for class for reverse string
        StringBuilder sB = new StringBuilder("Anju koule");
        System.out.println(sB.reverse());

        // reverse manually without using string class methods
        String str = "Sunil Koule";
        String revStr =  "";

        for (int i=str.length()-1; i>=0; i--) {
            revStr  = revStr + str.charAt(i);
        }
        System.out.println(revStr);
    }
}
