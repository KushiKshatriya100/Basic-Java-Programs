package filemanagement;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
public class CreateFile {
    public static void main(String args[]){
        // try{
        //     File myfile = new File("filemanagement/NewFile.txt");
        //     myfile.createNewFile();
        // }
        // catch(IOException e ){
        //     e.printStackTrace();
        // }
        try(FileWriter myfile = new FileWriter("filemanagement/NewFile.txt")){
            
            myfile.append("Hello I am Khushi Kshatriya");
            for(int i=0; i<10; i++){
                myfile.append("\nKhushi Kshatriya is a good girl");
                myfile.append("\nKhushi Kshatriya is a Intelligent girl");
            }
            myfile.close();
        }
        catch(FileNotFoundException e){
            e.printStackTrace();
        }
        catch(IOException e){
            e.printStackTrace();
        }

        // try(FileReader myfile = new FileReader("filemanagement/NewFile.txt")){
        //     int character;
        //    while((character = myfile.read()) != -1){
        //     System.out.print((char) character);
        //    }
        // }
        // catch(FileNotFoundException e){
        //     e.printStackTrace();
        // }
        // catch(IOException e){
        //     e.printStackTrace();
        // }
    }
}
