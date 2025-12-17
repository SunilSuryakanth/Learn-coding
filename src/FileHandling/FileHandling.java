package FileHandling;

import java.io.File;
import java.io.IOException;

public class FileHandling {
    public static void main(String[] args) throws IOException {
        File f = new File("C:\\Users\\Dell\\OneDrive\\Desktop\\Sunil.txt");
        if (f.createNewFile()) {
            System.out.println("File Successfully created...");
        } else {
            System.out.println("File Already Exist...");
        }
    }
}
