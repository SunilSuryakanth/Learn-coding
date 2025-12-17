public class Var_Args {
    public static void main(String[] args) {
        useVarArg u = new useVarArg();
        u.add(); u.add(3,5,6,6); u.add(5,5,5,5); u.add(3,5);
    }
}
class useVarArg {
    void add(int... a) {
        int sum = 0;
        for (int x : a) {
            sum = sum + x;
        }
        System.out.println("Addition is: " + sum);
    }
}
