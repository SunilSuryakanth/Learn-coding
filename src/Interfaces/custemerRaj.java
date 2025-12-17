package Interfaces;

interface custemerRaj {
        int amt = 5; // public + static + final
        void purchase(); // public + abstract
}
 class sellerSunil implements custemerRaj {
    public void purchase() {
        // amt = 6; // we can't do that coz the var is already final in interface
        System.out.println("Raj customer need " + amt + " kg rice");
    }
}
class check {
    public static void main(String[] args) {
        custemerRaj c = new sellerSunil();
        sellerSunil s = new sellerSunil(); // two are right
        c.purchase();
        // s.purchase(); // gives same output
        System.out.println(custemerRaj.amt); // this is static by default in interface

    }
}