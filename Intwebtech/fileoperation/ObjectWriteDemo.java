package fileoperation;
import java.io.*;

class Student implements Serializable {
    int rollno;
    String name;
    String city;

    // Constructor to initialize the student object
    Student(int rollno, String name, String city) {
        this.rollno = rollno;
        this.name = name;
        this.city = city;
    }

    // toString method to display object information
    public String toString() {
        return " RollNo is : " + rollno + " name : " + name + " city : " + city;
    }
}

public class ObjectWriteDemo {
    public static void main(String args[]) {
        // Create a student object
        Student s1 = new Student(101, "Ashok", "MCA");
        Student s2 = new Student(102, "Pratibha", "BCA");

        // Writing the object to the file
        try (FileOutputStream fout = new FileOutputStream("fileoperation/second.txt");
             ObjectOutputStream os = new ObjectOutputStream(fout)) {

            // Write the student object to the file
            os.writeObject(s1);
            System.out.println("Object written to second.txt successfully!");

        } catch (IOException e) {
            System.out.println("Error during object serialization: " + e.getMessage());
        }

        // Read the student object from the file
        try (FileInputStream fin = new FileInputStream("fileoperation/second.txt");
             ObjectInputStream oi = new ObjectInputStream(fin)) {

            // Deserialize the object
            Student s3 = (Student) oi.readObject();

            // Print the deserialized object
            System.out.println(s2);

        } catch (EOFException e) {
            System.out.println("End of file reached unexpectedly. This might indicate the file is empty or corrupted.");
        } catch (IOException e) {
            System.out.println("Error during object deserialization: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("Class not found during deserialization: " + e.getMessage());
        }
    }
}
