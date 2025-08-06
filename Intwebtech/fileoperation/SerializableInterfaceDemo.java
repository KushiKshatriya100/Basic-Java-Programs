package fileoperation;
// import java.io.Serializable;
import java.io.*;

class Person implements Serializable{
    int pid;
    String pname;
    Person(int pid, String pname){
        this.pid=pid;
        this.pname=pname;
    }
}
public class SerializableInterfaceDemo {
    public static void main(String args[]){
    Person pr = new Person(101,"Priya");
    Person pr1 = new Person(105,"Miya");
    try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("fileoperation/person.txt"))){
        oos.writeObject(pr);
        oos.writeObject(pr1);
        System.out.println("Object Serialized Successfully!");
    }
    catch(IOException e ){{
        e.printStackTrace();
    }}

    try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("fileoperation/person.txt"))) {
        Person p = (Person) ois.readObject();
        // Person p1 = (Person) ois.readObject();
        System.out.println("Deserialized: " + p.pid + ", " + p.pname);
    } catch (IOException | ClassNotFoundException e) {
        e.printStackTrace();
    }

}}
