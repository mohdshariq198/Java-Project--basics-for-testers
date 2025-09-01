package com.file;

import javax.imageio.IIOException;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.Scanner;

public class FileExample {
    public static void main(String[] args)  {
//        Scanner s = new Scanner(System.in);
//        System.out.println("Enter the file name: ");
//        s.nextLine();
//        try {
//            File f = new File("C:/Users/mohd.shariq/Downloads/NPI number resolved on Dev.pdf");
//            if (f.createNewFile()) {
//                System.out.println("File name is: " + f.getName() + "created successfully");
//            }
//            else {
//                System.out.println("File not created !");
//                //System.out.println("File already exist");
//            }
//        }catch (IOException e) {
//            System.out.println("An error Unexpected");
//            e.printStackTrace();
//        }
//            try {
//                FileWriter fw = new FileWriter("C:\\Users\\mohd.shariq\\Downloads\\selenium-java-4.34.0.txt");
//                fw.write("This is Automation");
//                fw.write("And Selenium is automation tool");
//                fw.write("23467789");
//                fw.close();
//                System.out.println("This file is successfully wrote: " + fw);
//           } catch (IOException e) {
//               System.out.println("An error occurred while writing");
//               e.printStackTrace();
//           }
//        }

        try {
            File fl = new File("C:\\Users\\mohd.shariq\\Documents\\myfile.txt ");
            if (fl.createNewFile()) {
                System.out.println("File name is: " + fl.getName() + "File created Successfully!");
            } else {
                System.out.println("File already exist!");
            }
            FileWriter fw = new FileWriter( "amanverma2675.txt");
            fw.write("This is automation");
            fw.write("\nAnd Selenium is automation tool");
            fw.write("\n76545637");
            fw.close();

            System.out.println("Successfully wrote the file");

        }catch (IOException e) {
            System.out.println("An error cooured.: ");
            e.printStackTrace();
        }
    }
}
