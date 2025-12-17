public class LogicalOperators {
    public static void main(String[] args) {

        System.out.println("Logical And(&&)");
        System.out.println((10>4) && (10>3)); //true
        System.out.println((10>4) && (10<3)); //false
        System.out.println((10<4) && (10<3)); //false

        System.out.println("Logical Or(||)");
        System.out.println((10>4) || (10>3)); //true
        System.out.println((10>4) || (10<3)); //true
        System.out.println((10<4) || (10<3)); //false

        System.out.println("Logical Not(!)");
        System.out.println(!(10>5)); //false
        System.out.println(!(10<5)); //true
    }
}
