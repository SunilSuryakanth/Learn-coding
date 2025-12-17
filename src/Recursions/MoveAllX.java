package Recursions;
// string str = "axbcxxd"; ---> abcdxxx;

public class MoveAllX {
    public static void movex(String str, int index, int count, String newString) {
        if (index == str.length()) {
            for (int i=1; i<=count; i++) {
                newString  = newString + 'x';
            }
            System.out.println(newString);
            return;
        }
        char currChar = str.charAt(index);
        if (currChar == 'x') {
            count++;
            movex(str,index+1,count,newString);
        } else {
            newString = newString + currChar;
            movex(str,index+1,count,newString);
        }
    }
    public static void main(String[] args) {
        String  str = "axbcxxd";
        movex(str,0,0,"");
    }
}
