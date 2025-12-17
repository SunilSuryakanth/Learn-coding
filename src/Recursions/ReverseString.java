package Recursions;

public class ReverseString {
    // abcd
    static void revStr(int index, String str) {
        if (index == 0) {
            System.out.print(str.charAt(index));
            return;
        }
        System.out.print(str.charAt(index));
        revStr(index-1, str);
    }
    public static void main(String[] args) {
        String str = "sunilkule";
        revStr(str.length()-1, str);

    }
}
