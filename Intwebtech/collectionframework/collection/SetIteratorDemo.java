package collectionframework.collection;
import java.util.Set;
import java.util.HashSet;
import java.util.Iterator;
public class SetIteratorDemo {
    public static void main(String ags[]){
        Set s = new HashSet();
        s.add(23);
        s.add(333);
        s.add(90);
        s.add("Khushi");
        s.add('p');

        Iterator itr = s.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
    }    
}
