class ClassObject { // this is blue print of class
    int a=3; String s = "Anju";
    void show() {
        System.out.println(a + " " + s);
    }
}
class test {
    public static void main(String[] args) {
        ClassObject co = new ClassObject(); // when we create obj memory occupies
        co.show();
    }
}

