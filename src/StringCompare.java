public class StringCompare {
    public static void main(String[] args) {
        String a = "anju"; // litrals
        String b = "anju";
        String str = new String("anju");
        String str1 = new String("anju");

        if (a == b) { // when it come same an litrals looks only object
            System.out.println("True");
        } else System.out.println("False");
        if (a == str) {
            System.out.println("True"); // here this say false
        } else System.out.println("false");
        if (a.equals(str)) {
            System.out.println("true");
        } else System.out.println("false");
        if (a.equals(b)) {
            System.out.println("True");
        }else System.out.println("false");
        if(str == str1) { // this is also wrong here also false
            System.out.println("True");
        } else System.out.println("False");
        if (str.equals(str1)) {
            System.out.println("true"); // this is the right way
        } else System.out.println("false");

    }
}
