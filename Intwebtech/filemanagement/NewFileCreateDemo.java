package filemanagement;
import java.io.File;
import java.nio.file.*;
import java.io.IOException;
public class NewFileCreateDemo {
    public static void main(String args[]){
        try{
        File f1 = new File("filemanagement/Khushi2.txt");
        f1.createNewFile();
        
        }catch(IOException e){
            e.printStackTrace();
        }
        Path p1 = Paths.get("filemanagement/Khushi2.txt");
        System.out.println("The path of the file is: " + p1);
        System.out.println("Hello");

    }
}

