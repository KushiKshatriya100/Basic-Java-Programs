package collectionframework.collection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ListIteratorDemo {
    public static void main(String args[]){
        List l = new ArrayList();
        l.add(10);
        l.add(24);
        l.add(2,89);
        l.add(3,12);
        l.add(345);
        
        Iterator itr = l.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }

        //ListIterator is also used for iterating element in the list
        ListIterator li = l.listIterator();
        while(li.hasNext()){
            System.out.println(li.next());
        }
        System.out.println("Hello i am khushi kshatriya!");
        //li.hasPrevious()
        while(li.hasPrevious()){
            System.out.println(li.previous());
        }
        
    }
}
