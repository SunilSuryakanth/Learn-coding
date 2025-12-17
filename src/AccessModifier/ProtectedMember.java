package AccessModifier;

public class ProtectedMember {
    protected void show() {
        System.out.println("Hello anju");
    }
}
class checkProtected {
    public static void main(String[] args) {
        ProtectedMember p = new ProtectedMember();
        p.show();
    }
}
