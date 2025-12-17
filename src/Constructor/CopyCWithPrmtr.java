package Constructor;

public class CopyCWithPrmtr {
    int x,y;
    CopyCWithPrmtr(int a,int b) {
        x = a; y = b;
        System.out.println(a +  " " + b);
    }
    CopyCWithPrmtr(CopyCWithPrmtr ref) {
        x = ref.x;
        y = ref.y;
        System.out.println(x + " " + y);
    }
}
class test {
    public static void main(String[] args) {
        CopyCWithPrmtr c = new CopyCWithPrmtr(33,5);
        CopyCWithPrmtr ref = new CopyCWithPrmtr(c);
    }
}

