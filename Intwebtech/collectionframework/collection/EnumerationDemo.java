package collectionframework.collection;

import java.util.Vector;
import java.util.Enumeration;

public class EnumerationDemo{
    public static void main(String args[]){
        Vector v = new Vector();
        v.add(90);
        v.add(12);
        v.add(34);
        v.add(78);

        Enumeration e = v.elements();
        while(e.hasMoreElements()){
            System.out.println(e.nextElement());
        }
    }
}