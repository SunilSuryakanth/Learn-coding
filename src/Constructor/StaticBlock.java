package Constructor;

public class StaticBlock {
    StaticBlock() {
        System.out.println("Lastly call after static and instance");
    }

    { // instance block
        System.out.println("2nd call after static block");
    }

    static {
        System.out.println("Love you anju");
    }

    public static void main(String[] args) {
        StaticBlock s = new StaticBlock();
}
}
