package FileHandling;

import java.io.FileWriter;
import java.io.IOException;

public class fileWriter {
    public static void main(String[] args) {
        try {
            FileWriter f = new FileWriter("C:\\Users\\Dell\\OneDrive\\Desktop\\Sunil.txt");
            try {
                f.write("Anju i love you ");
            } finally {
                f.close();
            }
            System.out.println("Successfully Data wrote in file");
        } catch (IOException i) {
            System.out.println(i);
        }
    }
}
