import java.util.Scanner; // this is packege is importent when we ra using Scanner class

public class ScannerClass {
    public static void main(String[] args) {
        int a,b;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter String Variable: ");
        a = sc.nextInt();
        b = sc.nextInt();

        System.out.println(a + " " +b);
    }
}
