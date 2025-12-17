           // Variables is Java

public class Variable {
    int a = 5; //Instance var // which is ridden out side the method
    static int d = 5;
    public static void main(String[] args) {
        /* Variable is the name of memory location In Other word we can say it is
        used defined name which is given by user / Variable can store any types of values.
        ex:- int a = 4; // 4 is a number in Jvm which name is a for accecces the number

        3Types of Variable
        * Local Variable * Static Variable * Instance Variable
         */
        Variable v = new Variable();
        int a = 3;
        a = 5;
        System.out.println(v.a);
        System.out.println(Variable.d);
        System.out.println(a);
         v.fun();
         v.fun();
         v.fun();
    }
    static int b = 5; // and static var also increase
    int c = 5; // this is increase
    void fun() {
        int a = 5; // but this is use for this method only when we to print another time this method
        // when this var print same number not any increment or decrement
        System.out.println(a + " " + b + " " + c);

        ++b; ++a; ++c;
    }
}
