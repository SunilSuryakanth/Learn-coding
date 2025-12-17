public class TypeCasting {
                 // Implicit TypeCasting
    public static void main(String[] args) {
        int a = 10; // 4 Bytes
        double b = a; // 8 Bytes
        System.out.println(b); //OutPut = 10.0 Easily converted
        TypeCasting.ExplicitTypeCasting();
    }
    static void ExplicitTypeCasting() {
                  // Explicit TypeCasting
        double c = 5.6; //8 Bytes
        int d = (int)c; // 4 Bytes
        System.out.println(d); // Chance for the data loss
    }
}
