package Interfaces;

public interface ClientWebD {
    void webDesign(); // public + abstract
    void webDevelop(); // public + abstract
}
abstract class RajTech implements ClientWebD {
    @Override
    public void webDesign() {
        System.out.println("Background white, top menu, tree dot buttons");
    }
}
class SunilTech extends RajTech {
    @Override // when we write overRide notation other coder easily learn what is it
    public void webDevelop() {
        System.out.println("Html for background ,menu for css, buttons code for javaScript" );
    }
    public static void main(String[] args) {
        ClientWebD c = new SunilTech();
        SunilTech s = new SunilTech(); // two are same
        s.webDesign();
        c.webDevelop();
    }
}
