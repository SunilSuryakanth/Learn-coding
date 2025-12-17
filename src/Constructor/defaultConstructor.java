package Constructor;

public class defaultConstructor {
    int a; String b; boolean c;
    defaultConstructor() { // default cnstrctr
        a =3; b = "Anju"; c=true;
        //System.out.println(a + " " +b + " " + c );
    }
    void display() {
        System.out.println(a + " " +b + " " + c );
    }
}
class checkDefault {
    public static void main(String[] args) {
        defaultConstructor d = new defaultConstructor();
        d.display();
    }
}