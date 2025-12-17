package AccessModifier;

public class PrivateMember {
    private void show() {
        System.out.println("Hello anju");
    }

    public static void main(String[] args) {
        PrivateMember p = new PrivateMember();
        p.show(); // this is accessable
    }
}