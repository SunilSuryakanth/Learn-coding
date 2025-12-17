public class AddTwoNumber {
    public static void main(String[] args) {
        int a,b;
        a =5; b = 6; // int a=5, b=6; //a=5,b=6; <- when wo got error
        int c = a+b;
        System.out.println(a+b); // printing a and b // 11
        System.out.println("Sum: " + a+b); //printing same output with msg this is wrong // Sum: 56
        System.out.println("Sum: " + (a+b)); // this is the right way to addTwoNumbers with msg //Sum: 11
        System.out.println("Sum: " + c); // this is also right way //Sum: 11
    }
}
