package fileoperation;
import java.io.*;
public class WriteDemo {
    public static void main (String args[]) throws IOException , FileNotFoundException{
        FileInputStream fin = new FileInputStream("fileoperation\\first.txt");
        FileOutputStream fout = new FileOutputStream("fileoperation\\second.txt",true);
        int i = fin.read();
        while(i!=-1){
            fout.write(i);
            i= fin.read();
        }
        System.out.println("File Read And Write Successfully !");
    }
}
