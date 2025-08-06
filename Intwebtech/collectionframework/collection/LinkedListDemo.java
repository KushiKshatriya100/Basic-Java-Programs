package collectionframework.collection;
import java.util.LinkedList;
import java.util.Iterator;
public class LinkedListDemo {
    public static void main(String args[]){
        LinkedList list = new LinkedList();
        list.add(200);
        list.add(90);
        list.add(45);
        list.add(800);
        LinkedList list1 = new LinkedList();
        list1.add(800);
        list1.add(45);
        list1.add(44);
        list1.add(90);
        list1.add(30);
        // list.add(list1);
        list.addAll(list1);
        System.out.println(list);
        System.out.println(list1);
        Iterator itr = list.iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
        list.removeAll(list1);
        System.out.println(list);
        System.out.println(list1);
        list1.clear();
        
        System.out.println(list);
        System.out.println(list1);
        
    }
}
