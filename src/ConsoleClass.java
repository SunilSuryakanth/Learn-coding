import java.io.Console;

public class ConsoleClass {
    public static void main(String[] args) {
        /*
        console is a predefined class that is available in package. it is used to get user input at runtime
        Note :-> 1. console class methods
        readLine for String object
        readPassword(); or charecter input in string type
         */
        String  str; char ch[]; // ch[] coz lots of char var stors in password
        Console c = System.console();
        System.out.println("Enter Username: ");
        str = c.readLine();
        System.out.println("Enter Password: ");
        ch = c.readPassword();
        String show = String.valueOf(ch);

        System.out.println("user name is: " + str);
        System.out.println("password is in code form we cant understand: " + ch);
        System.out.println("Password which we can see: " + show);
    }
}
