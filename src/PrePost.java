public class PrePost {
    public static void main(String[] args) {
        System.out.println("Welcome to PrePost Operators");
        int a = 10;
        System.out.println(a++); // post increment //Output -> 10 after print a value is (11)
        System.out.println(a); //Post incre 1st print after incre
        System.out.println(++a); //pre increment // Output -> 12 a value 11 -> 12
        System.out.println(a); //Pre 1st incre after print
        System.out.println(a--); // post decrement //Output -> 12 after print a value is (11)
        System.out.println(a); //Post decre 1st print after decre
        System.out.println(--a); // pre decrement //Output -> 10 a value is -> 11 -> 10
        System.out.println(a); //pre decre 1st decre after print


    }
}
