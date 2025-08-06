import java.io.*;
import java.io.FileInputStream;
public class ReadDemo{
    public static void main(String args[])  throws FileNotFoundException, IOException
    {
        FileInputStream fin = new FileInputStream("fileoperation\\second.txt");
        int i= fin.read();
        while(i!=-1){
            System.out.print((char)i);
            i= fin.read();
        }
        System.out.println("File Read Successfully");
    
    
    }
}