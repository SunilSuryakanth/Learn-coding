package FileHandling;

import java.io.File;

import java.io.IOException;
import java.util.Scanner;

public class ReadFileWithhasnextline {
    public static void main(String[] args) {
        try {
            File f = new File("C:\\Users\\Dell\\OneDrive\\Desktop\\Sunil.txt");
            Scanner sc = new Scanner(f);
            while (sc.hasNextLine()){
                System.out.println(sc.nextLine());
            }
        } catch (IOException e){
            System.out.println("Exception handled");
        }
    }
}
