public class Strings {
    public static void main(String[] args) {
        String a = "anju"; // using literals this is locate in string constant pool
        //System.out.println(a);
        String s = "anju"; // using literals
        System.out.println(s); // s also show same 1 object
        a.concat("Koule");// not possible like this coz s also same object
        System.out.println(a);
        a = a.concat("Koule");
        System.out.println(a); // this is possible here a create new object

        String str = new String("Sunil"); // this is locate in heam memory

        System.out.println(str);
        String str1 = new String("Sunil");
        System.out.println(str1);
        str.concat("Kumar"); // not possible
        System.out.println(str);
        str = str.concat("Kumar"); // this is possible
        System.out.println(str);
    }
}
