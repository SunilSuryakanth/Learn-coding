package FileHandling;

import java.io.FileReader;
import java.io.IOException;

public class FileReaderThrows {
    public static void main(String[] args) throws IOException {
        FileReader f = new FileReader("C:\\Users\\Dell\\OneDrive\\Desktop\\Sunil.txt");
        int i;
        while ((i = f.read()) != -1) {
            System.out.print((char) i);
        }
    }
}
