public class ReverseString {

    public static void main(String[] args) {
        //  String str = "abcd"; // reverse
        // for (char ch = str.length()-1)
        String str = "Sunil";
        String revStr = "";
        char ch;
        for (int i=0; i<str.length(); i++) {
            revStr = str.charAt(i) + revStr;
        }
        System.out.println(revStr);
    }
}
