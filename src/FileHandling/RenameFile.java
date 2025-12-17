package FileHandling;

import java.io.File;

public class RenameFile {
    public static void main(String[] args) {
        File f = new File("C:\\Users\\Dell\\OneDrive\\Desktop\\Sunil.txt");
        File newF = new File("C:\\Users\\Dell\\OneDrive\\Desktop\\Anju.txt");

        if (f.exists()) {
            System.out.println(f.renameTo(newF));
        } else {
            System.out.println("File does not exist");
        }
    }
}
