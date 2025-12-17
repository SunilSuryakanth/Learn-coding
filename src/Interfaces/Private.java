package Interfaces;

interface Private {
    default void call(){
        add(10,20);
    }
    static void calls() { // public
        sub(20,3);
    }
    private void add(int x,int y) {
        System.out.println("Addition is: " + (x+y));
    }
    private static void sub(int x,int y) {
        System.out.println("Subtraction is: " + (x-y));
    }
}
class main implements Private {
    private void mul(int x,int y) {
        System.out.println("Multiplication is: " + (x*y));

    }
    public static void main(String[] args) {
        main m = new main();
        m.call();
        Private.calls();
        m.mul(3,4);
    }
}
