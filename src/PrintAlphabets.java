public class PrintAlphabets {
    public static void main(String[] args) {
        //using for loop
        for (char i = 'a'; i<='z'; i++) {
            System.out.print(i + " ");
        }
        System.out.println(); // for new line
        //using do while loop
        char j = 'A';
        do {
            System.out.print(j + " ");
            j++;
        } while (j<='Z');
        System.out.println(); // for new line
        //using while loop
        char k = 'a';
        while (k<='z') {
            System.out.print(k + " ");
            k++;
        }
    }
}
