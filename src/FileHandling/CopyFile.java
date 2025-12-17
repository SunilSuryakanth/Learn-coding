package FileHandling;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class CopyFile {
    public static void main(String[] args) {
        try {
            FileInputStream f = new FileInputStream("C:\\Users\\Dell\\OneDrive\\Desktop\\Sunil.txt");
            FileOutputStream o =  new FileOutputStream("C:\\Users\\Dell\\OneDrive\\Desktop\\Anju.txt");
            try {
                int i;
                while ((i=f.read())!=-1) {
                    o.write((char)i);
                }
            }finally {
                f.close();
                System.out.println("File successfully copied");
            }
        }catch (IOException i) {
            System.out.println("Exception Handled..!");
        }
    }
}
