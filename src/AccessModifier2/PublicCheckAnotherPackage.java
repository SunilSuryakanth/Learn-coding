package AccessModifier2;

import AccessModifier.PublicMember;

public class PublicCheckAnotherPackage  {
    public static void main(String[] args) {
        PublicMember p = new PublicMember();
        p.show();
    }
}
