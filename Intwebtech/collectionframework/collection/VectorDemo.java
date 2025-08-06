package collectionframework.collection;
import java.util.Vector;
public class VectorDemo {
    public static void main(String args[]){
        Vector v = new Vector();
        v.add(39);
        v.add(1,42);
        v.add(1,23);
        v.add(1,88);
        System.out.println(v);
        v.removeElement(23);
        // v.removeAllElements();
        System.out.println(v);
        v.removeElementAt(1);;
        System.out.println(v);
    }
}
